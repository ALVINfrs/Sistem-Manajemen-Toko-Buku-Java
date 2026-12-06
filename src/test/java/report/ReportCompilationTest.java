package report;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class ReportCompilationTest {

    @ParameterizedTest
    @ValueSource(strings = {
        "/reports/lap_data_buku.jrxml",
        "/reports/lap_penjualan.jrxml",
        "/reports/lap_pembelian.jrxml",
        "/reports/lap_pendapatan.jrxml",
        "/reports/lap_retur.jrxml",
        "/reports/lap_laba_kotor.jrxml",
        "/reports/lap_supplier.jrxml",
        "/reports/faktur_pembelian.jrxml"
    })
    void testCompileAndFillAllReports(String jrxmlPath) throws Exception {
        try (InputStream in = getClass().getResourceAsStream(jrxmlPath)) {
            Assertions.assertNotNull(in, "Template report tidak ditemukan di classpath: " + jrxmlPath);
            JasperReport report = JasperCompileManager.compileReport(in);
            Assertions.assertNotNull(report, "Hasil kompilasi report bernilai null: " + jrxmlPath);

            Map<String, Object> params = new HashMap<>();
            params.put("APP_NAME", "Toko Buku Almira");
            params.put("PERIODE", "01 Januari 2026 s.d. 31 Januari 2026");
            params.put("KOTA", "Bandung");
            params.put("TGL_CETAK", "23 September 2026");
            params.put("PETUGAS", "Admin Test");
            params.put("PIMPINAN", "Pimpinan Test");
            params.put("TGL_TTD", "06 Desember 2026 14:30");
            params.put("NO_FAKTUR", "FB-20261111-0001");
            params.put("TANGGAL", "11 November 2026 09:30");
            params.put("SUPPLIER", "PT Supplier Test");
            params.put("ALAMAT_SUPPLIER", "Jl. Supplier No. 1");
            params.put("TELP_SUPPLIER", "021-123456");
            params.put("PENERIMA", "Admin Test");
            params.put("TOTAL", 0.0);
            params.put("TOTAL_QTY", 0);
            params.put("TOTAL_JENIS", 0);
            params.put("ALAMAT_TOKO", "Jl. Toko No. 1");
            params.put("TELP_TOKO", "021-999999");

            JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(Collections.emptyList());
            JasperPrint print = JasperFillManager.fillReport(report, params, ds);
            Assertions.assertNotNull(print, "JasperPrint bernilai null: " + jrxmlPath);

            byte[] pdfBytes = JasperExportManager.exportReportToPdf(print);
            Assertions.assertTrue(pdfBytes.length > 0, "PDF bytes kosong untuk: " + jrxmlPath);
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "/reports/lap_data_buku.jrxml",
        "/reports/lap_penjualan.jrxml",
        "/reports/lap_pembelian.jrxml",
        "/reports/lap_pendapatan.jrxml",
        "/reports/lap_retur.jrxml",
        "/reports/lap_laba_kotor.jrxml",
        "/reports/lap_supplier.jrxml"
    })
    void fillsWithSignatureDefaultsWhenParamsMissing(String jrxmlPath, @TempDir Path temp) throws Exception {
        Path out = temp.resolve("laporan.pdf");
        Map<String, Object> params = new HashMap<>();
        params.put("PERIODE", "01 Januari 2026 s.d. 31 Januari 2026");

        ReportHelper.exportPdf(jrxmlPath, Collections.emptyList(), params, out.toFile());

        Assertions.assertTrue(Files.size(out) > 0, "PDF default kosong untuk: " + jrxmlPath);
    }
}
