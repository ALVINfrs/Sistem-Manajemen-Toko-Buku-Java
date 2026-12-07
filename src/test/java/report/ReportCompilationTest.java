package report;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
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
    void fillsWithDrawnSignatureImage(String jrxmlPath, @TempDir Path temp) throws Exception {
        Map<String, Object> params = new HashMap<>();
        params.put("PERIODE", "01 November 2026 s.d. 30 November 2026");
        params.put("TTD_IMAGE", new ByteArrayInputStream(pngSatuGaris()));

        try (InputStream in = getClass().getResourceAsStream(jrxmlPath)) {
            Assertions.assertNotNull(in);
            JasperReport report = JasperCompileManager.compileReport(in);
            boolean punyaParam = false;
            for (var parameter : report.getParameters()) {
                if ("TTD_IMAGE".equals(parameter.getName())) {
                    punyaParam = true;
                }
            }
            Assertions.assertTrue(punyaParam,
                    "Template belum mendeklarasikan parameter TTD_IMAGE: " + jrxmlPath);

            boolean punyaGambar = false;
            for (var element : report.getSummary().getElements()) {
                if (element instanceof net.sf.jasperreports.engine.JRImage) {
                    var expression = ((net.sf.jasperreports.engine.JRImage) element)
                            .getExpression();
                    if (expression != null && expression.getText().contains("TTD_IMAGE")) {
                        punyaGambar = true;
                    }
                }
            }
            Assertions.assertTrue(punyaGambar,
                    "Blok tanda tangan belum memakai gambar TTD_IMAGE: " + jrxmlPath);

            JasperPrint print = JasperFillManager.fillReport(report, params,
                    new JRBeanCollectionDataSource(Collections.emptyList()));
            Assertions.assertNotNull(print);

            Path out = temp.resolve("ttd.pdf");
            JasperExportManager.exportReportToPdfFile(print, out.toString());
            Assertions.assertTrue(Files.size(out) > 0,
                    "PDF bergambar kosong untuk: " + jrxmlPath);
        }
    }

    private static byte[] pngSatuGaris() throws Exception {
        BufferedImage img = new BufferedImage(120, 40, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(3));
        g.drawLine(5, 30, 115, 10);
        g.dispose();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(img, "png", out);
        return out.toByteArray();
    }
}
