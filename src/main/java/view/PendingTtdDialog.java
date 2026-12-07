package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import model.PendingTtd;
import org.kordamp.ikonli.materialdesign2.MaterialDesignC;
import org.kordamp.ikonli.materialdesign2.MaterialDesignF;
import org.kordamp.ikonli.swing.FontIcon;
import util.NeoBrutalTheme;

/**
 * Daftar pengajuan TTD Admin yang menunggu persetujuan Pimpinan.
 * Memilih satu baris membuka Form Laporan dengan jenis/periode/filter yang sama.
 */
public class PendingTtdDialog extends JDialog {

    private static final Locale LOCALE_ID = new Locale("id", "ID");
    private static final NumberFormat FMT_RP = NumberFormat.getInstance(LOCALE_ID);
    private static final DateTimeFormatter FMT_PERIODE =
            DateTimeFormatter.ofPattern("dd MMM yyyy", LOCALE_ID);

    private final List<PendingTtd> items;
    private final Consumer<PendingTtd> onPeriksa;
    private final List<PendingTtd> tampil = new ArrayList<>();
    private JTable tblPending;
    private JButton btnPeriksa;

    public PendingTtdDialog(Frame owner, List<PendingTtd> items,
            Consumer<PendingTtd> onPeriksa) {
        super(owner, "Pengajuan Menunggu Persetujuan", true);
        this.items = items == null ? new ArrayList<>() : items;
        this.onPeriksa = onPeriksa;

        setLayout(new BorderLayout(12, 12));
        getContentPane().setBackground(NeoBrutalTheme.BG);
        ((JPanel) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel header = new JPanel(new BorderLayout(0, 2));
        header.setOpaque(false);
        JLabel kicker = NeoFormStyle.section("MENUNGGU PERSETUJUAN PIMPINAN");
        JLabel judul = new JLabel("Pengajuan Menunggu Persetujuan");
        judul.setFont(NeoBrutalTheme.display(18));
        judul.setForeground(NeoBrutalTheme.INK);
        JLabel subtitle = new JLabel("Semua pengajuan yang belum disetujui.");
        subtitle.setName("pending_periode");
        subtitle.setFont(NeoBrutalTheme.mono(10));
        subtitle.setForeground(NeoBrutalTheme.TEXT_MUTED);
        header.add(kicker, BorderLayout.NORTH);
        header.add(judul, BorderLayout.CENTER);
        header.add(subtitle, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Jenis", "Periode", "Filter", "Jumlah", "Total",
                        "Diajukan Oleh"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (PendingTtd p : this.items) {
            tampil.add(p);
            String admin = p.getAdmin() == null || p.getAdmin().isBlank()
                    ? "-" : p.getAdmin();
            model.addRow(new Object[]{
                p.getJenis(), periode(p.getPeriodeDari(), p.getPeriodeSampai()),
                p.getFilter(), p.getJumlahData(), formatRp(p.getTotalFinansial()), admin
            });
        }
        tblPending = new JTable(model);
        tblPending.setName("pending_table");
        tblPending.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        NeoTableStyle.apply(tblPending);
        tblPending.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    periksa();
                }
            }
        });
        tblPending.clearSelection();
        tblPending.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && btnPeriksa != null) {
                btnPeriksa.setEnabled(tblPending.getSelectedRow() >= 0);
            }
        });

        JPanel tengah = new JPanel(new BorderLayout(0, 6));
        tengah.setOpaque(false);
        JScrollPane scroll = NeoTableStyle.wrap(tblPending);
        tengah.add(scroll, BorderLayout.CENTER);
        if (tampil.isEmpty()) {
            JLabel kosong = new JLabel(
                    "Tidak ada pengajuan yang menunggu persetujuan.");
            kosong.setFont(NeoBrutalTheme.body(Font.PLAIN, 11));
            kosong.setForeground(NeoBrutalTheme.TEXT_MUTED);
            tengah.add(kosong, BorderLayout.SOUTH);
        }
        add(tengah, BorderLayout.CENTER);

        JPanel aksi = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        aksi.setOpaque(false);
        JButton btnTutup = NeoFormStyle.button("Tutup",
                FontIcon.of(MaterialDesignC.CLOSE, 16, NeoBrutalTheme.INK),
                NeoBrutalTheme.SECONDARY);
        btnTutup.setName("pending_tutup");
        btnTutup.addActionListener(e -> dispose());
        btnPeriksa = NeoFormStyle.button("Periksa",
                FontIcon.of(MaterialDesignF.FILE_SEARCH_OUTLINE, 16, NeoBrutalTheme.INK),
                NeoBrutalTheme.WARNING);
        btnPeriksa.setName("pending_periksa");
        btnPeriksa.setEnabled(false);
        btnPeriksa.addActionListener(e -> periksa());
        aksi.add(btnTutup);
        aksi.add(btnPeriksa);
        add(aksi, BorderLayout.SOUTH);

        setSize(720, 420);
        setMinimumSize(new Dimension(560, 320));
        setLocationRelativeTo(owner);
    }

    private void periksa() {
        int row = tblPending.getSelectedRow();
        if (row < 0 || row >= tampil.size()) {
            return;
        }
        PendingTtd pilihan = tampil.get(row);
        dispose();
        if (onPeriksa != null) {
            onPeriksa.accept(pilihan);
        }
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
