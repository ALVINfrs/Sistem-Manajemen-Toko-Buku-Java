package util;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.stream.Stream;
import model.RiwayatTtd;

/**
 * Menyimpan arsip tanda tangan laporan sebagai PDF + sidecar .properties.
 * Tidak memakai tabel database; arsip berada di arsip/laporan/YYYY/MM/.
 */
public class RiwayatTtdStore {

    private static final DateTimeFormatter FMT_WAKTU =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private static final DateTimeFormatter FMT_NAMA =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");

    private final Path root;

    public RiwayatTtdStore(Path root) {
        this.root = root.toAbsolutePath().normalize();
    }

    public static RiwayatTtdStore defaultStore() {
        return new RiwayatTtdStore(Paths.get(
                System.getProperty("user.dir"), "arsip", "laporan"));
    }

    public static String kodeJenis(String jenis) {
        if (jenis == null || jenis.isBlank()) {
            return "LAINNYA";
        }
        switch (jenis) {
            case "Penjualan":
                return "PENJUALAN";
            case "Laba Kotor / Margin":
                return "LABA_KOTOR";
            case "Pendapatan":
                return "PENDAPATAN";
            case "Pembelian":
                return "PEMBELIAN";
            case "Pengadaan Supplier":
                return "SUPPLIER";
            case "Retur Penjualan":
                return "RETUR";
            case "Data Master Barang":
                return "DATA_MASTER";
            default:
                return jenis.toUpperCase(Locale.ROOT).replaceAll("[^A-Z0-9]+", "_");
        }
    }

    public static String kunci(String jenis, String filter, LocalDate dari, LocalDate sampai) {
        String f = (filter == null || filter.isBlank()) ? "Semua" : filter;
        return kodeJenis(jenis) + "|" + f + "|"
                + (dari == null ? "-" : dari) + "|"
                + (sampai == null ? "-" : sampai);
    }

    public Path getRoot() {
        return root;
    }

    public Path folder(RiwayatTtd data) {
        LocalDateTime waktu = data.getWaktuArsip() != null
                ? data.getWaktuArsip() : LocalDateTime.now();
        return root.resolve(String.format("%04d", waktu.getYear()))
                .resolve(String.format("%02d", waktu.getMonthValue()));
    }

    public String namaDasar(RiwayatTtd data) {
        String dari = data.getPeriodeDari() == null ? "snapshot" : data.getPeriodeDari().toString();
        String sampai = data.getPeriodeSampai() == null ? "snapshot" : data.getPeriodeSampai().toString();
        LocalDateTime waktu = data.getWaktuArsip() != null
                ? data.getWaktuArsip() : LocalDateTime.now();
        return "TTD_" + kodeJenis(data.getJenis()) + "_" + dari + "_" + sampai
                + "_" + FMT_NAMA.format(waktu);
    }

    public Path pdfTarget(RiwayatTtd data) {
        return folder(data).resolve(namaDasar(data) + ".pdf");
    }

    public Path pngTarget(Path pdf) {
        String name = pdf.getFileName().toString();
        int dot = name.lastIndexOf('.');
        String base = dot > 0 ? name.substring(0, dot) : name;
        return pdf.resolveSibling(base + ".png");
    }

    public Path simpanPng(Path pdf, byte[] pngBytes) throws IOException {
        Path target = pngTarget(pdf);
        Files.createDirectories(target.getParent());
        Files.write(target, pngBytes);
        return target;
    }

    public byte[] bacaPng(RiwayatTtd data) {
        if (data == null || data.getFileTtdPng() == null
                || data.getFileTtdPng().isBlank()) {
            return null;
        }
        Path file = resolve(data.getFileTtdPng());
        if (!Files.isRegularFile(file)) {
            return null;
        }
        try {
            return Files.readAllBytes(file);
        } catch (IOException e) {
            return null;
        }
    }

    public Path pngAdminTarget(Path pdf) {
        String name = pdf.getFileName().toString();
        int dot = name.lastIndexOf('.');
        String base = dot > 0 ? name.substring(0, dot) : name;
        return pdf.resolveSibling(base + "_admin.png");
    }

    public Path simpanPngAdmin(Path pdf, byte[] pngBytes) throws IOException {
        Path target = pngAdminTarget(pdf);
        Files.createDirectories(target.getParent());
        Files.write(target, pngBytes);
        return target;
    }

    public byte[] bacaPngAdmin(RiwayatTtd data) {
        if (data == null || data.getFileTtdAdminPng() == null
                || data.getFileTtdAdminPng().isBlank()) {
            return null;
        }
        Path file = resolve(data.getFileTtdAdminPng());
        if (!Files.isRegularFile(file)) {
            return null;
        }
        try {
            return Files.readAllBytes(file);
        } catch (IOException e) {
            return null;
        }
    }

    public void simpanSidecar(RiwayatTtd data, Path pdf) throws IOException {
        if (data.getWaktu() == null
                && RiwayatTtd.STATUS_DISETUJUI.equals(data.getStatusEfektif())) {
            data.setWaktu(LocalDateTime.now());
        }
        if (data.getKunci() == null) {
            data.setKunci(kunci(data.getJenis(), data.getFilter(),
                    data.getPeriodeDari(), data.getPeriodeSampai()));
        }
        Path absolutePdf = pdf.toAbsolutePath().normalize();
        Files.createDirectories(absolutePdf.getParent());
        data.setFilePdf(pathRelatif(absolutePdf));

        Properties p = new Properties();
        p.setProperty("kunci", data.getKunci());
        p.setProperty("jenis", nullSafe(data.getJenis()));
        p.setProperty("filter", nullSafe(data.getFilter()));
        p.setProperty("periode_dari", data.getPeriodeDari() == null ? "" : data.getPeriodeDari().toString());
        p.setProperty("periode_sampai", data.getPeriodeSampai() == null ? "" : data.getPeriodeSampai().toString());
        p.setProperty("jumlah_data", Integer.toString(data.getJumlahData()));
        p.setProperty("total_finansial", Double.toString(data.getTotalFinansial()));
        p.setProperty("pimpinan", nullSafe(data.getPimpinan()));
        p.setProperty("status", data.getStatusEfektif());
        p.setProperty("admin", nullSafe(data.getAdmin()));
        if (data.getWaktu() != null) {
            p.setProperty("waktu", FMT_WAKTU.format(data.getWaktu()));
        }
        if (data.getWaktuAdmin() != null) {
            p.setProperty("waktu_admin", FMT_WAKTU.format(data.getWaktuAdmin()));
        }
        p.setProperty("file_pdf", data.getFilePdf());
        if (data.getFileTtdPng() != null && !data.getFileTtdPng().isBlank()) {
            p.setProperty("file_ttd_png", data.getFileTtdPng());
        }
        if (data.getFileTtdAdminPng() != null && !data.getFileTtdAdminPng().isBlank()) {
            p.setProperty("file_ttd_admin_png", data.getFileTtdAdminPng());
        }

        Path sidecar = sidecarPath(absolutePdf);
        try (Writer writer = Files.newBufferedWriter(sidecar, StandardCharsets.UTF_8)) {
            p.store(writer, "Arsip tanda tangan laporan");
        }
    }

    public List<RiwayatTtd> bacaSemua() {
        if (!Files.isDirectory(root)) {
            return new ArrayList<>();
        }
        List<RiwayatTtd> hasil = new ArrayList<>();
        try (Stream<Path> walk = Files.walk(root)) {
            walk.filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().endsWith(".properties"))
                    .map(this::bacaSatu)
                    .filter(Objects::nonNull)
                    .forEach(hasil::add);
        } catch (IOException e) {
            return new ArrayList<>();
        }
        hasil.sort(Comparator.comparing(RiwayatTtd::getWaktuArsip,
                Comparator.nullsLast(Comparator.reverseOrder())));
        return hasil;
    }

    public RiwayatTtd cariTerbaru(String kunci) {
        for (RiwayatTtd data : bacaSemua()) {
            if (Objects.equals(kunci, data.getKunci())) {
                return data;
            }
        }
        return null;
    }

    public RiwayatTtd cariAktif(String kunci) {
        for (RiwayatTtd data : bacaSemua()) {
            if (!Objects.equals(kunci, data.getKunci())) {
                continue;
            }
            if (RiwayatTtd.STATUS_DIGANTIKAN.equals(data.getStatusEfektif())) {
                continue;
            }
            return data;
        }
        return null;
    }

    public RiwayatTtd cariMenunggu(String kunci) {
        for (RiwayatTtd data : bacaSemua()) {
            if (Objects.equals(kunci, data.getKunci())
                    && RiwayatTtd.STATUS_MENUNGGU.equals(data.getStatusEfektif())) {
                return data;
            }
        }
        return null;
    }

    public boolean sudahDisetujui(String kunci) {
        RiwayatTtd data = cariAktif(kunci);
        return data != null
                && RiwayatTtd.STATUS_DISETUJUI.equals(data.getStatusEfektif());
    }

    public boolean sudahTtd(String kunci) {
        return sudahDisetujui(kunci);
    }

    public List<RiwayatTtd> daftarMenunggu() {
        Map<String, RiwayatTtd> unik = new LinkedHashMap<>();
        for (RiwayatTtd data : bacaSemua()) {
            if (RiwayatTtd.STATUS_MENUNGGU.equals(data.getStatusEfektif())) {
                unik.putIfAbsent(data.getKunci(), data);
            }
        }
        return new ArrayList<>(unik.values());
    }

    public List<RiwayatTtd> daftarDisetujui() {
        List<RiwayatTtd> hasil = new ArrayList<>();
        for (RiwayatTtd data : bacaSemua()) {
            if (RiwayatTtd.STATUS_DISETUJUI.equals(data.getStatusEfektif())) {
                hasil.add(data);
            }
        }
        return hasil;
    }

    public int tandaiDigantikan(String kunci, String kecualiFilePdf) throws IOException {
        int count = 0;
        for (RiwayatTtd data : bacaSemua()) {
            if (!Objects.equals(kunci, data.getKunci())) {
                continue;
            }
            if (!RiwayatTtd.STATUS_MENUNGGU.equals(data.getStatusEfektif())) {
                continue;
            }
            if (kecualiFilePdf != null && kecualiFilePdf.equals(data.getFilePdf())) {
                continue;
            }
            data.setStatus(RiwayatTtd.STATUS_DIGANTIKAN);
            simpanSidecar(data, resolve(data.getFilePdf()));
            count++;
        }
        return count;
    }

    public Path resolve(String relativePath) {
        return root.resolve(relativePath).normalize();
    }

    public String pathRelatif(Path file) {
        return root.relativize(file.toAbsolutePath().normalize()).toString().replace('\\', '/');
    }

    private RiwayatTtd bacaSatu(Path file) {
        Properties p = new Properties();
        try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            p.load(reader);
            String kunci = p.getProperty("kunci");
            if (kunci == null || kunci.isBlank()) {
                return null;
            }
            RiwayatTtd data = new RiwayatTtd();
            data.setKunci(kunci);
            data.setJenis(p.getProperty("jenis", ""));
            data.setFilter(p.getProperty("filter", ""));
            data.setPeriodeDari(parseDate(p.getProperty("periode_dari")));
            data.setPeriodeSampai(parseDate(p.getProperty("periode_sampai")));
            data.setJumlahData(parseInt(p.getProperty("jumlah_data")));
            data.setTotalFinansial(parseDouble(p.getProperty("total_finansial")));
            data.setPimpinan(p.getProperty("pimpinan", ""));
            data.setStatus(p.getProperty("status", RiwayatTtd.STATUS_DISETUJUI));
            data.setAdmin(p.getProperty("admin", ""));
            data.setWaktu(parseDateTime(p.getProperty("waktu")));
            data.setWaktuAdmin(parseDateTime(p.getProperty("waktu_admin")));
            data.setFilePdf(p.getProperty("file_pdf", ""));
            data.setFileTtdPng(blankToNull(p.getProperty("file_ttd_png")));
            data.setFileTtdAdminPng(blankToNull(p.getProperty("file_ttd_admin_png")));
            return data;
        } catch (Exception e) {
            return null;
        }
    }

    private static Path sidecarPath(Path pdf) {
        String name = pdf.getFileName().toString();
        int dot = name.lastIndexOf('.');
        String base = dot > 0 ? name.substring(0, dot) : name;
        return pdf.resolveSibling(base + ".properties");
    }

    private static LocalDate parseDate(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return LocalDate.parse(value);
    }

    private static LocalDateTime parseDateTime(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return LocalDateTime.parse(value, FMT_WAKTU);
    }

    private static int parseInt(String value) {
        try {
            return value == null || value.isBlank() ? 0 : Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static double parseDouble(String value) {
        try {
            return value == null || value.isBlank() ? 0d : Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0d;
        }
    }

    private static String nullSafe(String value) {
        return value == null ? "" : value;
    }

    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value;
    }
}
