package util;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import model.PendingTtd;
import model.RiwayatTtd;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PendingTtdHelperTest {

    @Test
    void saringRemovesAlreadySignedCandidates(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        PendingTtd signed = pending("Penjualan", "Semua", 10);
        PendingTtd unsigned = pending("Pembelian", "Semua", 5);

        RiwayatTtd data = sampleFrom(signed);
        Path pdf = store.pdfTarget(data);
        Files.createDirectories(pdf.getParent());
        Files.write(pdf, new byte[]{1});
        store.simpanSidecar(data, pdf);

        List<PendingTtd> hasil = PendingTtdHelper.saring(List.of(signed, unsigned), store);

        assertEquals(1, hasil.size());
        assertEquals("Pembelian", hasil.get(0).getJenis());
    }

    @Test
    void hitungPengajuanMenungguMapsAdminFields(@TempDir Path temp) throws Exception {
        RiwayatTtdStore store = new RiwayatTtdStore(temp);
        RiwayatTtd data = samplePending("Admin Toko");
        Path pdf = store.pdfTarget(data);
        Files.createDirectories(pdf.getParent());
        Files.write(pdf, new byte[]{1});
        store.simpanSidecar(data, pdf);

        List<PendingTtd> hasil = PendingTtdHelper.hitungPengajuanMenunggu(store);

        assertEquals(1, hasil.size());
        assertEquals("Admin Toko", hasil.get(0).getAdmin());
        assertEquals(data.getKunci(), hasil.get(0).getKunci());
        assertEquals(data.getWaktuAdmin(), hasil.get(0).getWaktuPengajuan());
        assertEquals(data.getFilePdf(), hasil.get(0).getFilePdf());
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

    private PendingTtd pending(String jenis, String filter, int jumlah) {
        PendingTtd p = new PendingTtd();
        p.setJenis(jenis);
        p.setFilter(filter);
        p.setPeriodeDari(LocalDate.of(2026, 12, 1));
        p.setPeriodeSampai(LocalDate.of(2026, 12, 6));
        p.setJumlahData(jumlah);
        p.setTotalFinansial(1000d * jumlah);
        return p;
    }

    private RiwayatTtd sampleFrom(PendingTtd p) {
        RiwayatTtd data = new RiwayatTtd();
        data.setKunci(RiwayatTtdStore.kunci(p.getJenis(), p.getFilter(),
                p.getPeriodeDari(), p.getPeriodeSampai()));
        data.setJenis(p.getJenis());
        data.setFilter(p.getFilter());
        data.setPeriodeDari(p.getPeriodeDari());
        data.setPeriodeSampai(p.getPeriodeSampai());
        data.setJumlahData(p.getJumlahData());
        data.setTotalFinansial(p.getTotalFinansial());
        data.setPimpinan("Pimpinan Toko");
        data.setWaktu(LocalDateTime.of(2026, 12, 6, 14, 30));
        return data;
    }
}
