package view;

import dao.BukuDAO;
import dao.BukuDAOImpl;
import dao.PenjualanDAO;
import dao.PenjualanDAOImpl;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.LapGrafik;
import model.LapTerlaris;
import model.PendingTtd;
import model.RiwayatTtd;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.kordamp.ikonli.materialdesign2.MaterialDesignC;
import org.kordamp.ikonli.swing.FontIcon;
import util.NeoBrutalTheme;
import util.NeoChartStyle;
import util.NeoShadowBorder;
import util.PendingTtdHelper;
import util.PeriodeData;
import util.RiwayatTtdStore;

/**
 * Dashboard lengkap untuk Pimpinan: KPI bulan data terakhir, dua grafik,
 * status 7 jenis laporan, daftar belum ditandatangani, dan tanda tangan terbaru.
 */
public class FormDashboardPimpinan extends JPanel {

    private static final Locale LOCALE_ID = new Locale("id", "ID");
    private static final NumberFormat FMT_RP = NumberFormat.getInstance(LOCALE_ID);
    private static final DateTimeFormatter FMT_PERIODE =
            DateTimeFormatter.ofPattern("dd MMM yyyy", LOCALE_ID);
    private static final DateTimeFormatter FMT_WAKTU =
            DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm", LOCALE_ID);

    private static final String[] JENIS_LAPORAN = {
        "Penjualan", "Laba Kotor / Margin", "Pendapatan", "Pembelian",
        "Pengadaan Supplier", "Retur Penjualan", "Data Master Barang"
    };

    private final PenjualanDAO penjualanDAO = new PenjualanDAOImpl();
    private final BukuDAO bukuDAO = new BukuDAOImpl();
    private final RiwayatTtdStore ttdStore = RiwayatTtdStore.defaultStore();
    private final Consumer<PendingTtd> onPeriksa;

    private final List<PendingTtd> pendingTampil = new ArrayList<>();
    private final List<RiwayatTtd> recentTampil = new ArrayList<>();
    private JTable tblPending;
    private JTable tblRecent;
    private DefaultTableModel modelPending;
    private DefaultTableModel modelRecent;
    private JButton btnPeriksa;
    private JButton btnBukaPdf;

    public FormDashboardPimpinan(Consumer<PendingTtd> onPeriksa) {
        this.onPeriksa = onPeriksa;

        setLayout(new BorderLayout(0, 12));
        setBackground(NeoBrutalTheme.BG);
        setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        add(new NeoPageHeader("RINGKASAN PIMPINAN", "Dashboard Pimpinan",
                "Pantau performa toko dan laporan yang menunggu tanda tangan.", null),
                BorderLayout.NORTH);

        LocalDate acuan = PeriodeData.tanggalTerakhir();
        LocalDate awalBulan = PeriodeData.awalBulan(acuan);
        LocalDate akhirBulan = PeriodeData.akhirBulan(acuan);

        double omzet = 0;
        for (LapGrafik g : penjualanDAO.omzetPerHari(awalBulan, akhirBulan)) {
            omzet += g.getNilai();
        }
        double laba = 0;
        for (model.LapLabaKotor l : penjualanDAO.lapLabaKotor(awalBulan, akhirBulan)) {
            laba += l.getLabaKotor();
        }
        int transaksi = penjualanDAO.lapPenjualan(awalBulan, akhirBulan).size();
        int item = penjualanDAO.itemTerjual(awalBulan, akhirBulan);
        int stokMenipis = bukuDAO.getStokMenipis().size();

        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));

        body.add(buildPeriodeBadge(acuan));
        body.add(Box.createVerticalStrut(8));
        body.add(buildTopRow(omzet, laba, transaksi, item, stokMenipis, acuan));
        body.add(Box.createVerticalStrut(10));
        body.add(buildCharts(acuan, awalBulan, akhirBulan));
        body.add(Box.createVerticalStrut(10));
        body.add(buildStatusChips(awalBulan, akhirBulan));
        body.add(Box.createVerticalStrut(10));
        body.add(buildPendingPanel(awalBulan, akhirBulan));
        body.add(Box.createVerticalStrut(10));
        body.add(buildRecentPanel());

        JScrollPane scroll = new JScrollPane(body);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(NeoBrutalTheme.BG);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel buildPeriodeBadge(LocalDate acuan) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

        JLabel badge = new JLabel("Periode data: " + PeriodeData.labelBulan(acuan));
        badge.setName("pimpinan_periode");
        badge.setFont(NeoBrutalTheme.mono(10));
        badge.setOpaque(true);
        badge.setBackground(NeoBrutalTheme.WARNING);
        badge.setForeground(NeoBrutalTheme.INK);
        badge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(NeoBrutalTheme.INK, 2),
                BorderFactory.createEmptyBorder(3, 9, 3, 9)));
        row.add(badge);
        return row;
    }

    private JPanel buildTopRow(double omzet, double laba, int transaksi, int item,
            int stokMenipis, LocalDate acuan) {
        JPanel top = new JPanel(new GridBagLayout());
        top.setOpaque(false);
        top.setAlignmentX(Component.LEFT_ALIGNMENT);
        top.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        GridBagConstraints hero = new GridBagConstraints();
        hero.gridx = 0;
        hero.gridy = 0;
        hero.weightx = 0.56;
        hero.weighty = 1;
        hero.fill = GridBagConstraints.BOTH;
        hero.insets = new Insets(0, 0, 0, 12);
        top.add(buildHero(omzet, acuan), hero);

        JPanel kpi = new JPanel(new GridLayout(2, 2, 8, 8));
        kpi.setOpaque(false);
        kpi.add(kartuKpi(formatRp(laba), "LABA KOTOR", "pimpinan_laba",
                NeoBrutalTheme.SUCCESS));
        kpi.add(kartuKpi(String.valueOf(transaksi), "TRANSAKSI", "pimpinan_transaksi",
                NeoBrutalTheme.BRAND_TEAL));
        kpi.add(kartuKpi(String.valueOf(item), "ITEM TERJUAL", "pimpinan_item",
                NeoBrutalTheme.WARNING));
        kpi.add(kartuKpi(String.valueOf(stokMenipis), "STOK MENIPIS", "pimpinan_stok",
                NeoBrutalTheme.PRIMARY));

        GridBagConstraints kpiPos = new GridBagConstraints();
        kpiPos.gridx = 1;
        kpiPos.weightx = 0.44;
        kpiPos.weighty = 1;
        kpiPos.fill = GridBagConstraints.BOTH;
        top.add(kpi, kpiPos);
        return top;
    }

    private JPanel buildHero(double omzet, LocalDate acuan) {
        JPanel hero = new JPanel(new BorderLayout(12, 0));
        hero.setName("pimpinan_omzet");
        hero.setBackground(NeoBrutalTheme.BRAND_MAROON);
        hero.setBorder(BorderFactory.createCompoundBorder(
                new NeoShadowBorder(),
                BorderFactory.createEmptyBorder(14, 18, 14, 18)));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        JLabel kicker = new JLabel("OMZET " + PeriodeData.labelBulan(acuan).toUpperCase(LOCALE_ID));
        kicker.setFont(NeoBrutalTheme.mono(10));
        kicker.setForeground(NeoBrutalTheme.WARNING);
        kicker.setAlignmentX(LEFT_ALIGNMENT);

        JLabel value = new JLabel("Rp " + FMT_RP.format(omzet));
        value.setFont(NeoBrutalTheme.display(30));
        value.setForeground(NeoBrutalTheme.BG);
        value.setAlignmentX(LEFT_ALIGNMENT);

        JLabel sub = new JLabel("Akumulasi penjualan bulan data terakhir");
        sub.setFont(NeoBrutalTheme.body(Font.PLAIN, 11));
        sub.setForeground(Color.decode("#F3DFCD"));
        sub.setAlignmentX(LEFT_ALIGNMENT);

        text.add(kicker);
        text.add(Box.createVerticalStrut(4));
        text.add(value);
        text.add(Box.createVerticalStrut(3));
        text.add(sub);

        JLabel icon = new JLabel(FontIcon.of(
                MaterialDesignC.CASH, 48, NeoBrutalTheme.WARNING));
        hero.add(text, BorderLayout.CENTER);
        hero.add(icon, BorderLayout.EAST);
        return hero;
    }

    private JPanel kartuKpi(String angka, String label, String name, Color bg) {
        JPanel card = new JPanel(new BorderLayout(0, 1));
        card.setName(name);
        card.setBackground(bg);
        card.setBorder(BorderFactory.createCompoundBorder(
                new NeoShadowBorder(2, NeoBrutalTheme.INK, NeoBrutalTheme.INK),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)));

        JLabel value = new JLabel(angka);
        value.setFont(NeoBrutalTheme.display(16));
        value.setForeground(NeoBrutalTheme.INK);

        JLabel caption = new JLabel(label);
        caption.setFont(NeoBrutalTheme.mono(9));
        caption.setForeground(NeoBrutalTheme.INK);

        card.add(value, BorderLayout.CENTER);
        card.add(caption, BorderLayout.SOUTH);
        return card;
    }

    private JPanel buildCharts(LocalDate acuan, LocalDate awalBulan, LocalDate akhirBulan) {
        JPanel charts = new JPanel(new GridLayout(1, 2, 12, 0));
        charts.setOpaque(false);
        charts.setAlignmentX(Component.LEFT_ALIGNMENT);
        charts.setMaximumSize(new Dimension(Integer.MAX_VALUE, 210));

        // 30 hari yang berakhir pada tanggal transaksi terakhir.
        DefaultCategoryDataset omzetDs = new DefaultCategoryDataset();
        for (LapGrafik g : penjualanDAO.omzetPerHari(acuan.minusDays(29), acuan)) {
            omzetDs.addValue(g.getNilai(), "Omzet", g.getLabel());
        }
        JFreeChart omzetChart = ChartFactory.createBarChart(
                "", "Tanggal", "Rp", omzetDs,
                PlotOrientation.VERTICAL, false, true, false);
        charts.add(chartCard("Omzet 30 Hari",
                "Berakhir " + FMT_PERIODE.format(acuan), omzetChart));

        List<LapTerlaris> terlaris = penjualanDAO.lapTerlaris(awalBulan, akhirBulan);
        DefaultCategoryDataset topDs = new DefaultCategoryDataset();
        int n = Math.min(5, terlaris.size());
        for (int i = 0; i < n; i++) {
            LapTerlaris t = terlaris.get(i);
            topDs.addValue(t.getTotalQty(), "Qty", potongJudul(t.getJudul()));
        }
        JFreeChart topChart = ChartFactory.createBarChart(
                "", "Buku", "Qty", topDs,
                PlotOrientation.VERTICAL, false, true, false);
        charts.add(chartCard("Top 5 Buku",
                terlaris.isEmpty() ? "Belum ada penjualan bulan ini"
                        : "5 buku terlaris " + PeriodeData.labelBulan(acuan),
                topChart));

        return charts;
    }

    private JPanel chartCard(String title, String subtitle, JFreeChart chart) {
        JPanel wrap = new JPanel(new BorderLayout(0, 6));
        wrap.setOpaque(false);

        JPanel head = new JPanel();
        head.setOpaque(false);
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(NeoBrutalTheme.display(13));
        lblTitle.setForeground(NeoBrutalTheme.INK);
        lblTitle.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblSub = new JLabel(subtitle);
        lblSub.setFont(NeoBrutalTheme.mono(9));
        lblSub.setForeground(NeoBrutalTheme.TEXT_MUTED);
        lblSub.setAlignmentX(LEFT_ALIGNMENT);

        head.add(lblTitle);
        head.add(Box.createVerticalStrut(2));
        head.add(lblSub);

        NeoChartStyle.apply(chart);
        wrap.add(head, BorderLayout.NORTH);
        wrap.add(NeoChartStyle.card(chart), BorderLayout.CENTER);
        return wrap;
    }

    private String potongJudul(String judul) {
        if (judul == null) {
            return "-";
        }
        return judul.length() <= 18 ? judul : judul.substring(0, 17) + "\u2026";
    }

    private JPanel buildStatusChips(LocalDate awalBulan, LocalDate akhirBulan) {
        JPanel wrap = new JPanel(new BorderLayout(0, 6));
        wrap.setOpaque(false);
        wrap.setAlignmentX(Component.LEFT_ALIGNMENT);
        wrap.setMaximumSize(new Dimension(Integer.MAX_VALUE, 78));

        JLabel title = new JLabel("Status Tanda Tangan " + PeriodeData.labelBulan(awalBulan));
        title.setFont(NeoBrutalTheme.display(13));
        title.setForeground(NeoBrutalTheme.INK);
        wrap.add(title, BorderLayout.NORTH);

        JPanel chips = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        chips.setOpaque(false);
        for (String jenis : JENIS_LAPORAN) {
            boolean sudah = sudahDisetujui(jenis, awalBulan, akhirBulan);
            JLabel chip = new JLabel(chipJenis(jenis) + (sudah ? " \u2713" : " \u2022"));
            chip.setName("chip_" + jenis.replaceAll("[^A-Za-z0-9]", "_"));
            chip.setFont(NeoBrutalTheme.mono(9));
            chip.setOpaque(true);
            chip.setBackground(sudah ? NeoBrutalTheme.SUCCESS : NeoBrutalTheme.WARNING);
            chip.setForeground(NeoBrutalTheme.INK);
            chip.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(NeoBrutalTheme.INK, 1),
                    BorderFactory.createEmptyBorder(3, 7, 3, 7)));
            chips.add(chip);
        }
        wrap.add(chips, BorderLayout.CENTER);
        return wrap;
    }

    private boolean sudahDisetujui(String jenis, LocalDate awalBulan, LocalDate akhirBulan) {
        if ("Data Master Barang".equals(jenis)) {
            return ttdStore.sudahDisetujui(RiwayatTtdStore.kunci(jenis, "Buku", null, null))
                    && ttdStore.sudahDisetujui(RiwayatTtdStore.kunci(jenis, "ATK", null, null));
        }
        return ttdStore.sudahDisetujui(
                RiwayatTtdStore.kunci(jenis, "Semua", awalBulan, akhirBulan));
    }

    private String chipJenis(String jenis) {
        switch (jenis) {
            case "Laba Kotor / Margin":
                return "Laba Kotor";
            case "Pengadaan Supplier":
                return "Supplier";
            case "Retur Penjualan":
                return "Retur";
            case "Data Master Barang":
                return "Data Master";
            default:
                return jenis;
        }
    }

    private JPanel buildPendingPanel(LocalDate awalBulan, LocalDate akhirBulan) {
        JPanel panel = panelCard();
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 230));

        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        JLabel title = new JLabel("Menunggu Persetujuan");
        title.setFont(NeoBrutalTheme.display(14));
        title.setForeground(NeoBrutalTheme.INK);
        head.add(title, BorderLayout.WEST);
        panel.add(head, BorderLayout.NORTH);

        modelPending = new DefaultTableModel(
                new String[]{"Jenis", "Periode", "Filter", "Jumlah", "Total",
                        "Diajukan Oleh"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (PendingTtd p : PendingTtdHelper.hitungPengajuanMenunggu(ttdStore)) {
            pendingTampil.add(p);
            String admin = p.getAdmin() == null || p.getAdmin().isBlank()
                    ? "-" : p.getAdmin();
            modelPending.addRow(new Object[]{
                p.getJenis(), periode(p.getPeriodeDari(), p.getPeriodeSampai()),
                p.getFilter(), p.getJumlahData(), formatRp(p.getTotalFinansial()), admin
            });
        }
        tblPending = new JTable(modelPending);
        tblPending.setName("pimpinan_pending_table");
        tblPending.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        NeoTableStyle.apply(tblPending);
        tblPending.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    periksaPending();
                }
            }
        });
        JScrollPane scroll = NeoTableStyle.wrap(tblPending);
        scroll.setPreferredSize(new Dimension(0, 140));
        panel.add(scroll, BorderLayout.CENTER);

        JPanel bawah = new JPanel(new BorderLayout(8, 0));
        bawah.setOpaque(false);
        JLabel status = new JLabel(pendingTampil.isEmpty()
                ? "Tidak ada pengajuan yang menunggu."
                : pendingTampil.size() + " pengajuan menunggu persetujuan.");
        status.setFont(NeoBrutalTheme.body(Font.PLAIN, 11));
        status.setForeground(NeoBrutalTheme.TEXT_MUTED);
        bawah.add(status, BorderLayout.WEST);

        btnPeriksa = NeoFormStyle.button("Periksa",
                FontIcon.of(MaterialDesignC.CLIPBOARD_CHECK_OUTLINE, 16, NeoBrutalTheme.INK),
                NeoBrutalTheme.WARNING);
        btnPeriksa.setName("btnPeriksaPending");
        btnPeriksa.setEnabled(!pendingTampil.isEmpty());
        btnPeriksa.addActionListener(e -> periksaPending());
        bawah.add(btnPeriksa, BorderLayout.EAST);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private void periksaPending() {
        int row = tblPending.getSelectedRow();
        if (row < 0 || row >= pendingTampil.size()) {
            JOptionPane.showMessageDialog(this, "Pilih satu laporan terlebih dahulu.",
                    "Belum Dipilih", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (onPeriksa != null) {
            onPeriksa.accept(pendingTampil.get(row));
        }
    }

    private JPanel buildRecentPanel() {
        JPanel panel = panelCard();
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 230));

        JLabel title = new JLabel("Tanda Tangan Terbaru");
        title.setFont(NeoBrutalTheme.display(14));
        title.setForeground(NeoBrutalTheme.INK);
        panel.add(title, BorderLayout.NORTH);

        modelRecent = new DefaultTableModel(
                new String[]{"Jenis", "Filter", "Pimpinan", "Waktu"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        List<RiwayatTtd> semua = ttdStore.daftarDisetujui();
        for (RiwayatTtd data : semua) {
            if (recentTampil.size() >= 5) {
                break;
            }
            recentTampil.add(data);
            modelRecent.addRow(new Object[]{
                data.getJenis(), data.getFilter(), data.getPimpinan(),
                data.getWaktu() == null ? "-" : data.getWaktu().format(FMT_WAKTU)
            });
        }
        tblRecent = new JTable(modelRecent);
        tblRecent.setName("pimpinan_recent_table");
        tblRecent.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        NeoTableStyle.apply(tblRecent);
        tblRecent.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    bukaPdfRecent();
                }
            }
        });
        JScrollPane scroll = NeoTableStyle.wrap(tblRecent);
        scroll.setPreferredSize(new Dimension(0, 140));
        panel.add(scroll, BorderLayout.CENTER);

        JPanel bawah = new JPanel(new BorderLayout(8, 0));
        bawah.setOpaque(false);
        JLabel status = new JLabel(recentTampil.isEmpty()
                ? "Belum ada tanda tangan."
                : recentTampil.size() + " tanda tangan terakhir.");
        status.setFont(NeoBrutalTheme.body(Font.PLAIN, 11));
        status.setForeground(NeoBrutalTheme.TEXT_MUTED);
        bawah.add(status, BorderLayout.WEST);

        btnBukaPdf = NeoFormStyle.button("Buka PDF",
                FontIcon.of(org.kordamp.ikonli.materialdesign2.MaterialDesignF.FILE_PDF_BOX,
                        16, NeoBrutalTheme.INK),
                NeoBrutalTheme.SECONDARY);
        btnBukaPdf.setName("btnBukaPdfRecent");
        btnBukaPdf.setEnabled(!recentTampil.isEmpty());
        btnBukaPdf.addActionListener(e -> bukaPdfRecent());
        bawah.add(btnBukaPdf, BorderLayout.EAST);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private void bukaPdfRecent() {
        int row = tblRecent.getSelectedRow();
        if (row < 0 || row >= recentTampil.size()) {
            JOptionPane.showMessageDialog(this, "Pilih satu arsip terlebih dahulu.",
                    "Belum Dipilih", JOptionPane.WARNING_MESSAGE);
            return;
        }
        RiwayatTtd data = recentTampil.get(row);
        Path file = ttdStore.resolve(data.getFilePdf());
        if (!Files.exists(file)) {
            JOptionPane.showMessageDialog(this,
                    "File PDF tidak ditemukan:\n" + file.toAbsolutePath(),
                    "File Hilang", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(file.toFile());
            } else {
                JOptionPane.showMessageDialog(this,
                        "PDF tersimpan di:\n" + file.toAbsolutePath(),
                        "Buka PDF", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal membuka PDF:\n" + file.toAbsolutePath(),
                    "Gagal Buka PDF", JOptionPane.WARNING_MESSAGE);
        }
    }

    private JPanel panelCard() {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setBackground(NeoBrutalTheme.SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new NeoShadowBorder(),
                BorderFactory.createEmptyBorder(9, 12, 9, 12)));
        return panel;
    }

    private String periode(LocalDate dari, LocalDate sampai) {
        if (dari == null || sampai == null) {
            return "Snapshot";
        }
        return FMT_PERIODE.format(dari) + " s.d. " + FMT_PERIODE.format(sampai);
    }

    private String formatRp(double value) {
        return "Rp " + FMT_RP.format(Math.round(value));
    }
}
