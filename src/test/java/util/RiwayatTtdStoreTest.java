package util;

import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Properties;
import model.RiwayatTtd;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RiwayatTtdStoreTest {

    @Test
    void keyNormalizesReportTypeAndDates() {
        assertEquals("PENJUALAN|Semua|2026-12-01|2026-12-06",
                RiwayatTtdStore.kunci("Penjualan", "Semua",
                        LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 6)));
    }

    @Test
    void dataMasterKeyUsesSnapshot() {
        assertEquals("DATA_MASTER|Buku|-|-",
                RiwayatTtdStore.kunci("Data Master Barang", "Buku", null, null));
    }

    @Test
    void sidecarRoundTripsUtf8Name(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        RiwayatTtd data = sample("Pimpinan Toko");
        Path pdf = store.pdfTarget(data);
        Files.createDirectories(pdf.getParent());
        Files.write(pdf, new byte[]{1});
        store.simpanSidecar(data, pdf);

        List<RiwayatTtd> all = store.bacaSemua();
        assertEquals(1, all.size());
        assertEquals("Pimpinan Toko", all.get(0).getPimpinan());
        assertEquals(store.pathRelatif(pdf), all.get(0).getFilePdf());
    }

    @Test
    void latestSignatureWinsForSameKey(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        RiwayatTtd first = sample("Pimpinan Lama");
        first.setWaktu(LocalDateTime.of(2026, 12, 6, 14, 30));
        RiwayatTtd second = sample("Pimpinan Baru");
        second.setWaktu(LocalDateTime.of(2026, 12, 6, 15, 45));

        for (RiwayatTtd data : List.of(first, second)) {
            Path pdf = store.pdfTarget(data);
            Files.createDirectories(pdf.getParent());
            Files.write(pdf, new byte[]{1});
            store.simpanSidecar(data, pdf);
        }

        RiwayatTtd latest = store.cariTerbaru(first.getKunci());
        assertEquals("Pimpinan Baru", latest.getPimpinan());
        assertEquals(LocalDateTime.of(2026, 12, 6, 15, 45), latest.getWaktu());
    }

    @Test
    void missingRootReturnsEmptyList(@TempDir Path temp) {
        RiwayatTtdStore store = new RiwayatTtdStore(temp.resolve("tidak-ada"));
        assertTrue(store.bacaSemua().isEmpty());
        assertNull(store.cariTerbaru("PENJUALAN|Semua|-|-"));
    }

    @Test
    void pngSavedNextToPdfAndRoundTrips(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        RiwayatTtd data = sample("Pimpinan Toko");
        Path pdf = store.pdfTarget(data);
        Files.createDirectories(pdf.getParent());
        Files.write(pdf, new byte[]{1});

        byte[] png = new byte[]{(byte) 0x89, 'P', 'N', 'G'};
        Path pngPath = store.simpanPng(pdf, png);
        assertEquals(pdf.resolveSibling(
                pdf.getFileName().toString().replace(".pdf", ".png")), pngPath);

        data.setFileTtdPng(store.pathRelatif(pngPath));
        store.simpanSidecar(data, pdf);

        RiwayatTtd loaded = store.bacaSemua().get(0);
        assertEquals(data.getFileTtdPng(), loaded.getFileTtdPng());
        assertArrayEquals(png, store.bacaPng(loaded));
    }

    @Test
    void oldSidecarWithoutPngLoadsAsNull(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        RiwayatTtd data = sample("Pimpinan Toko");
        Path pdf = store.pdfTarget(data);
        Files.createDirectories(pdf.getParent());
        Files.write(pdf, new byte[]{1});
        store.simpanSidecar(data, pdf);

        RiwayatTtd loaded = store.bacaSemua().get(0);
        assertNull(loaded.getFileTtdPng());
        assertNull(store.bacaPng(loaded));
    }

    @Test
    void missingPngFileReturnsNull(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        RiwayatTtd data = sample("Pimpinan Toko");
        Path pdf = store.pdfTarget(data);
        Files.createDirectories(pdf.getParent());
        Files.write(pdf, new byte[]{1});
        data.setFileTtdPng("2026/12/tidak-ada.png");
        store.simpanSidecar(data, pdf);

        RiwayatTtd loaded = store.bacaSemua().get(0);
        assertEquals("2026/12/tidak-ada.png", loaded.getFileTtdPng());
        assertNull(store.bacaPng(loaded));
    }

    @Test
    void malformedSidecarIsSkipped(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        Path folder = temp.resolve("2026").resolve("12");
        Files.createDirectories(folder);
        Files.writeString(folder.resolve("rusak.properties"), "bukan=sidecar");

        assertTrue(store.bacaSemua().isEmpty());
    }

    @Test
    void pendingSidecarRoundTripsAdminFields(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        RiwayatTtd data = samplePending("Admin Toko");
        Path pdf = store.pdfTarget(data);
        Files.createDirectories(pdf.getParent());
        Files.write(pdf, new byte[]{1});
        byte[] png = new byte[]{(byte) 0x89, 'P', 'N', 'G'};
        Path pngPath = store.simpanPngAdmin(pdf, png);
        data.setFileTtdAdminPng(store.pathRelatif(pngPath));
        store.simpanSidecar(data, pdf);

        RiwayatTtd loaded = store.bacaSemua().get(0);
        assertEquals(RiwayatTtd.STATUS_MENUNGGU, loaded.getStatusEfektif());
        assertEquals("Admin Toko", loaded.getAdmin());
        assertEquals(LocalDateTime.of(2026, 12, 7, 9, 15), loaded.getWaktuAdmin());
        assertNull(loaded.getWaktu());
        assertEquals(loaded.getWaktuAdmin(), loaded.getWaktuArsip());
        assertArrayEquals(png, store.bacaPngAdmin(loaded));
        assertTrue(loaded.getFileTtdAdminPng().endsWith("_admin.png"));
        assertEquals(loaded.getKunci(), store.cariMenunggu(loaded.getKunci()).getKunci());
        assertEquals(loaded.getKunci(), store.cariAktif(loaded.getKunci()).getKunci());
        assertFalse(store.sudahDisetujui(loaded.getKunci()));
    }

    @Test
    void oldSidecarWithoutStatusDefaultsToApproved(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        Path folder = temp.resolve("2026").resolve("12");
        Files.createDirectories(folder);
        Properties p = new Properties();
        p.setProperty("kunci", "PENJUALAN|Semua|2026-12-01|2026-12-06");
        p.setProperty("jenis", "Penjualan");
        p.setProperty("filter", "Semua");
        p.setProperty("periode_dari", "2026-12-01");
        p.setProperty("periode_sampai", "2026-12-06");
        p.setProperty("jumlah_data", "13");
        p.setProperty("total_finansial", "123456.0");
        p.setProperty("pimpinan", "Pimpinan Lama");
        p.setProperty("waktu", "2026-12-06T14:30:00");
        p.setProperty("file_pdf", "2026/12/TTD_PENJUALAN_lama.pdf");
        try (Writer writer = Files.newBufferedWriter(
                folder.resolve("lama.properties"), StandardCharsets.UTF_8)) {
            p.store(writer, "sidecar lama");
        }

        RiwayatTtd loaded = store.bacaSemua().get(0);
        assertEquals(RiwayatTtd.STATUS_DISETUJUI, loaded.getStatusEfektif());
        assertEquals("", loaded.getAdmin());
        assertNull(loaded.getWaktuAdmin());
        assertNull(loaded.getFileTtdAdminPng());
        assertEquals(LocalDateTime.of(2026, 12, 6, 14, 30), loaded.getWaktuArsip());
        assertTrue(store.sudahDisetujui(loaded.getKunci()));
        assertTrue(store.daftarMenunggu().isEmpty());
        assertEquals(1, store.daftarDisetujui().size());
    }

    @Test
    void daftarMenungguKeepsLatestPerKeyAndSkipsReplaced(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        String kunci = RiwayatTtdStore.kunci("Penjualan", "Semua",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 6));

        RiwayatTtd oldPending = samplePending("Admin Lama");
        oldPending.setKunci(kunci);
        oldPending.setWaktuAdmin(LocalDateTime.of(2026, 12, 7, 9, 0));
        RiwayatTtd newPending = samplePending("Admin Baru");
        newPending.setKunci(kunci);
        newPending.setWaktuAdmin(LocalDateTime.of(2026, 12, 7, 10, 0));
        RiwayatTtd replaced = samplePending("Admin Digantikan");
        replaced.setKunci(kunci);
        replaced.setStatus(RiwayatTtd.STATUS_DIGANTIKAN);
        replaced.setWaktuAdmin(LocalDateTime.of(2026, 12, 7, 11, 0));
        RiwayatTtd approved = sample("Pimpinan Toko");
        approved.setKunci(RiwayatTtdStore.kunci("Pembelian", "Semua",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 6)));

        for (RiwayatTtd data : List.of(oldPending, newPending, replaced, approved)) {
            Path pdf = store.pdfTarget(data);
            Files.createDirectories(pdf.getParent());
            Files.write(pdf, new byte[]{1});
            store.simpanSidecar(data, pdf);
        }

        List<RiwayatTtd> menunggu = store.daftarMenunggu();
        assertEquals(1, menunggu.size());
        assertEquals("Admin Baru", menunggu.get(0).getAdmin());
        assertEquals(1, store.daftarDisetujui().size());
        assertEquals("Pimpinan Toko", store.daftarDisetujui().get(0).getPimpinan());
    }

    @Test
    void tandaiDigantikanRewritesOldPendingOnly(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        RiwayatTtd oldData = samplePending("Admin Lama");
        oldData.setWaktuAdmin(LocalDateTime.of(2026, 12, 7, 9, 0));
        Path oldPdf = store.pdfTarget(oldData);
        Files.createDirectories(oldPdf.getParent());
        Files.write(oldPdf, new byte[]{1});
        store.simpanSidecar(oldData, oldPdf);
        String oldFilePdf = oldData.getFilePdf();

        RiwayatTtd newData = samplePending("Admin Baru");
        newData.setWaktuAdmin(LocalDateTime.of(2026, 12, 7, 10, 0));
        Path newPdf = store.pdfTarget(newData);
        Files.createDirectories(newPdf.getParent());
        Files.write(newPdf, new byte[]{1});
        store.simpanSidecar(newData, newPdf);

        int diubah = store.tandaiDigantikan(newData.getKunci(), newData.getFilePdf());

        assertEquals(1, diubah);
        RiwayatTtd oldLoaded = store.bacaSemua().stream()
                .filter(d -> oldFilePdf.equals(d.getFilePdf()))
                .findFirst().orElseThrow();
        assertEquals(RiwayatTtd.STATUS_DIGANTIKAN, oldLoaded.getStatusEfektif());
        assertEquals(oldFilePdf, oldLoaded.getFilePdf());
        assertTrue(Files.exists(store.resolve(oldFilePdf)));
        RiwayatTtd newLoaded = store.cariMenunggu(newData.getKunci());
        assertNotNull(newLoaded);
        assertEquals("Admin Baru", newLoaded.getAdmin());
    }

    @Test
    void sudahDisetujuiOnlyTrueForApproved(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        String menungguKey = RiwayatTtdStore.kunci("Penjualan", "Semua", null, null);
        RiwayatTtd menunggu = samplePending("Admin Menunggu");
        menunggu.setKunci(menungguKey);
        Path pdf1 = store.pdfTarget(menunggu);
        Files.createDirectories(pdf1.getParent());
        Files.write(pdf1, new byte[]{1});
        store.simpanSidecar(menunggu, pdf1);

        String digantikanKey = RiwayatTtdStore.kunci("Pembelian", "Semua", null, null);
        RiwayatTtd digantikan = samplePending("Admin Digantikan");
        digantikan.setKunci(digantikanKey);
        digantikan.setStatus(RiwayatTtd.STATUS_DIGANTIKAN);
        Path pdf2 = store.pdfTarget(digantikan);
        Files.createDirectories(pdf2.getParent());
        Files.write(pdf2, new byte[]{1});
        store.simpanSidecar(digantikan, pdf2);

        String disetujuiKey = RiwayatTtdStore.kunci("Retur Penjualan", "Semua", null, null);
        RiwayatTtd disetujui = sample("Pimpinan Toko");
        disetujui.setKunci(disetujuiKey);
        Path pdf3 = store.pdfTarget(disetujui);
        Files.createDirectories(pdf3.getParent());
        Files.write(pdf3, new byte[]{1});
        store.simpanSidecar(disetujui, pdf3);

        assertFalse(store.sudahDisetujui(menungguKey));
        assertFalse(store.sudahDisetujui(digantikanKey));
        assertTrue(store.sudahDisetujui(disetujuiKey));
        assertFalse(store.sudahTtd(menungguKey));
        assertTrue(store.sudahTtd(disetujuiKey));
        assertEquals(disetujuiKey, store.cariAktif(disetujuiKey).getKunci());
    }

    private RiwayatTtd samplePending(String admin) {
        RiwayatTtd data = new RiwayatTtd();
        data.setKunci(RiwayatTtdStore.kunci("Penjualan", "Semua",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 6)));
        data.setJenis("Penjualan");
        data.setFilter("Semua");
        data.setPeriodeDari(LocalDate.of(2026, 12, 1));
        data.setPeriodeSampai(LocalDate.of(2026, 12, 6));
        data.setJumlahData(13);
        data.setTotalFinansial(123456.0);
        data.setStatus(RiwayatTtd.STATUS_MENUNGGU);
        data.setAdmin(admin);
        data.setWaktuAdmin(LocalDateTime.of(2026, 12, 7, 9, 15));
        return data;
    }

    private RiwayatTtd sample(String pimpinan) {
        RiwayatTtd data = new RiwayatTtd();
        data.setKunci(RiwayatTtdStore.kunci("Penjualan", "Semua",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 6)));
        data.setJenis("Penjualan");
        data.setFilter("Semua");
        data.setPeriodeDari(LocalDate.of(2026, 12, 1));
        data.setPeriodeSampai(LocalDate.of(2026, 12, 6));
        data.setJumlahData(13);
        data.setTotalFinansial(123456.0);
        data.setPimpinan(pimpinan);
        data.setWaktu(LocalDateTime.of(2026, 12, 6, 14, 30));
        return data;
    }
}
