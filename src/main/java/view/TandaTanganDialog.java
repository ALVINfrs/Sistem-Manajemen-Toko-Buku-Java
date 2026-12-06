package view;

import java.awt.BorderLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import util.NeoBrutalTheme;

/**
 * Dialog konfirmasi sebelum laporan diarsipkan dan ditandatangani Pimpinan.
 * Tanpa catatan, tanpa alur tolak; hanya setuju atau batal.
 */
public class TandaTanganDialog extends JDialog {

    private static final Locale LOCALE_ID = new Locale("id", "ID");
    private static final NumberFormat FMT_RP = NumberFormat.getInstance(LOCALE_ID);

    private boolean disetujui;

    public TandaTanganDialog(Frame owner, String jenis, String periode, String filter,
            int jumlahData, double totalFinansial, String namaPimpinan) {
        super(owner, "Periksa & Tandatangani", true);

        setLayout(new BorderLayout(12, 12));
        getContentPane().setBackground(NeoBrutalTheme.BG);
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel header = new JPanel(new BorderLayout(0, 2));
        header.setOpaque(false);
        header.add(NeoFormStyle.section("PERIKSA LAPORAN"), BorderLayout.NORTH);
        JLabel judul = new JLabel("Periksa & Tandatangani");
        judul.setFont(NeoBrutalTheme.display(20));
        judul.setForeground(NeoBrutalTheme.INK);
        header.add(judul, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);

        JPanel card = NeoFormStyle.card(new GridLayout(0, 2, 8, 8));
        tambahBaris(card, "Jenis Laporan", jenis);
        tambahBaris(card, "Periode", periode);
        tambahBaris(card, "Filter", filter);
        tambahBaris(card, "Jumlah Data", jumlahData + " baris");
        tambahBaris(card, "Total Finansial", "Rp " + FMT_RP.format(totalFinansial));
        tambahBaris(card, "Pimpinan", namaPimpinan);
        add(card, BorderLayout.CENTER);

        JPanel bawah = new JPanel(new BorderLayout(8, 8));
        bawah.setOpaque(false);

        JLabel warning = new JLabel(
                "<html>PDF akan diarsipkan dan tidak bisa diubah setelah ditandatangani.</html>");
        warning.setFont(NeoBrutalTheme.body(java.awt.Font.PLAIN, 11));
        warning.setForeground(NeoBrutalTheme.BRAND_MAROON);
        warning.setBorder(BorderFactory.createEmptyBorder(0, 4, 4, 4));
        bawah.add(warning, BorderLayout.NORTH);

        JPanel aksi = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        aksi.setOpaque(false);
        JButton btnBatal = NeoFormStyle.button("Batal", null, NeoBrutalTheme.SECONDARY);
        btnBatal.setName("ttd_batal");
        btnBatal.addActionListener(e -> dispose());
        JButton btnSetuju = NeoFormStyle.button("Tandatangani", null, NeoBrutalTheme.SUCCESS);
        btnSetuju.setName("ttd_setuju");
        btnSetuju.addActionListener(e -> {
            disetujui = true;
            dispose();
        });
        aksi.add(btnBatal);
        aksi.add(btnSetuju);
        bawah.add(aksi, BorderLayout.SOUTH);

        add(bawah, BorderLayout.SOUTH);

        pack();
        setSize(520, Math.max(420, getHeight()));
        setLocationRelativeTo(owner);
    }

    public boolean disetujui() {
        return disetujui;
    }

    private void tambahBaris(JPanel card, String label, String nilai) {
        JLabel l = NeoFormStyle.label(label);
        JLabel v = new JLabel(nilai == null || nilai.isBlank() ? "-" : nilai);
        v.setFont(NeoBrutalTheme.body(java.awt.Font.BOLD, 12));
        v.setForeground(NeoBrutalTheme.INK);
        card.add(l);
        card.add(v);
    }
}
