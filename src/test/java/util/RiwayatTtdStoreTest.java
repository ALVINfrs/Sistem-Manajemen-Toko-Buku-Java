package util;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import model.RiwayatTtd;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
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
