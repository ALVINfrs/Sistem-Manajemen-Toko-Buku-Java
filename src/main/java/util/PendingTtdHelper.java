package util;

import dao.BukuDAO;
import dao.BukuDAOImpl;
import dao.PembelianDAO;
import dao.PembelianDAOImpl;
import dao.PenjualanDAO;
import dao.PenjualanDAOImpl;
import dao.ReturDAO;
import dao.ReturDAOImpl;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.LapLabaKotor;
import model.LapPembelian;
import model.LapPendapatan;
import model.LapPenjualan;
import model.LapRetur;
import model.LapStok;
import model.LapSupplier;
import model.PendingTtd;
import model.RiwayatTtd;

/**
 * Menghitung laporan yang belum ditandatangani untuk satu periode.
 * Tidak menyentuh database selain lewat DAO laporan yang sudah ada.
 */
public class PendingTtdHelper {

    private static final String SEMUA = "Semua";

    public static List<PendingTtd> hitungPeriode(LocalDate awal, LocalDate sampai) {
        List<PendingTtd> kandidat = new ArrayList<>();

        PenjualanDAO penjualanDAO = new PenjualanDAOImpl();
        PembelianDAO pembelianDAO = new PembelianDAOImpl();
        ReturDAO returDAO = new ReturDAOImpl();
        BukuDAO bukuDAO = new BukuDAOImpl();

        List<LapPenjualan> penjualan = penjualanDAO.lapPenjualan(awal, sampai);
        if (!penjualan.isEmpty()) {
            double total = penjualan.stream().mapToDouble(LapPenjualan::getTotal).sum();
            kandidat.add(pending("Penjualan", SEMUA, awal, sampai, penjualan.size(), total));
        }

        List<LapLabaKotor> laba = penjualanDAO.lapLabaKotor(awal, sampai);
        if (!laba.isEmpty()) {
            double total = laba.stream().mapToDouble(LapLabaKotor::getLabaKotor).sum();
            kandidat.add(pending("Laba Kotor / Margin", SEMUA, awal, sampai, laba.size(), total));
        }

        List<LapPendapatan> pendapatan = penjualanDAO.lapPendapatan(awal, sampai);
        if (!pendapatan.isEmpty()) {
            double total = pendapatan.stream().mapToDouble(LapPendapatan::getLaba).sum();
            kandidat.add(pending("Pendapatan", SEMUA, awal, sampai, pendapatan.size(), total));
        }

        List<LapPembelian> pembelian = pembelianDAO.lapPembelian(awal, sampai);
        if (!pembelian.isEmpty()) {
            double total = pembelian.stream().mapToDouble(LapPembelian::getTotal).sum();
            kandidat.add(pending("Pembelian", SEMUA, awal, sampai, pembelian.size(), total));
        }

        List<LapSupplier> supplier = pembelianDAO.lapSupplier(awal, sampai);
        int fakturSupplier = supplier.stream().mapToInt(LapSupplier::getTotalFaktur).sum();
        if (fakturSupplier > 0) {
            double total = supplier.stream().mapToDouble(LapSupplier::getTotalBiaya).sum();
            kandidat.add(pending("Pengadaan Supplier", SEMUA, awal, sampai, supplier.size(), total));
        }

        List<LapRetur> retur = returDAO.lapRetur(awal, sampai);
        if (!retur.isEmpty()) {
            double total = retur.stream().mapToDouble(LapRetur::getTotalRefund).sum();
            kandidat.add(pending("Retur Penjualan", SEMUA, awal, sampai, retur.size(), total));
        }

        List<LapStok> stok = bukuDAO.lapDataBuku();
        tambahDataMaster(kandidat, stok, "Buku");
        tambahDataMaster(kandidat, stok, "ATK");

        return saring(kandidat, RiwayatTtdStore.defaultStore());
    }

    public static List<PendingTtd> hitungPengajuanMenunggu() {
        return hitungPengajuanMenunggu(RiwayatTtdStore.defaultStore());
    }

    public static List<PendingTtd> hitungPengajuanMenunggu(RiwayatTtdStore store) {
        List<PendingTtd> hasil = new ArrayList<>();
        if (store == null) {
            return hasil;
        }
        for (RiwayatTtd data : store.daftarMenunggu()) {
            PendingTtd p = PendingTtd.fromRiwayat(data);
            if (p != null) {
                hasil.add(p);
            }
        }
        return hasil;
    }

    public static List<PendingTtd> saring(List<PendingTtd> kandidat, RiwayatTtdStore store) {
        List<PendingTtd> hasil = new ArrayList<>();
        for (PendingTtd p : kandidat) {
            String kunci = RiwayatTtdStore.kunci(p.getJenis(), p.getFilter(),
                    p.getPeriodeDari(), p.getPeriodeSampai());
            if (!store.sudahDisetujui(kunci)) {
                hasil.add(p);
            }
        }
        return hasil;
    }

    private static void tambahDataMaster(List<PendingTtd> kandidat, List<LapStok> semua, String jenis) {
        List<LapStok> filtered = semua.stream()
                .filter(s -> s.getJenis() != null
                        && jenis.equalsIgnoreCase(s.getJenis().trim()))
                .toList();
        if (filtered.isEmpty()) {
            return;
        }
        double total = filtered.stream()
                .mapToDouble(s -> s.getStok() * s.getHargaJual())
                .sum();
        kandidat.add(pending("Data Master Barang", jenis, null, null, filtered.size(), total));
    }

    private static PendingTtd pending(String jenis, String filter, LocalDate dari,
            LocalDate sampai, int jumlah, double total) {
        PendingTtd p = new PendingTtd();
        p.setJenis(jenis);
        p.setFilter(filter == null || filter.isBlank()
                ? SEMUA
                : filter);
        p.setPeriodeDari(dari);
        p.setPeriodeSampai(sampai);
        p.setJumlahData(jumlah);
        p.setTotalFinansial(total);
        return p;
    }
}
