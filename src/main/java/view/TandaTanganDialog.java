package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import util.NeoBrutalTheme;

/**
 * Dialog konfirmasi tanda tangan laporan. Admin menggambar TTD untuk diajukan,
 * Pimpinan menggambar TTD untuk menyetujui pengajuan Admin. Gambar boleh kosong
 * tetapi harus dikonfirmasi. Tanpa catatan, tanpa alur tolak.
 */
public class TandaTanganDialog extends JDialog {

    private static final Locale LOCALE_ID = new Locale("id", "ID");
    private static final NumberFormat FMT_RP = NumberFormat.getInstance(LOCALE_ID);
    private static final Color PEN_BIRU = new Color(0x1E, 0x3A, 0x8A);

    private final SignaturePad signaturePad;
    private final String peran;
    private boolean disetujui;
    private byte[] ttdPng;

    public TandaTanganDialog(Frame owner, String jenis, String periode, String filter,
            int jumlahData, double totalFinansial, String namaPimpinan) {
        this(owner, jenis, periode, filter, jumlahData, totalFinansial,
                namaPimpinan, "Pimpinan");
    }

    public TandaTanganDialog(Frame owner, String jenis, String periode, String filter,
            int jumlahData, double totalFinansial, String nama, String peran) {
        super(owner, "Periksa & Tandatangani", true);
        this.peran = peran == null || peran.isBlank() ? "Pimpinan" : peran;
        boolean admin = "Admin".equalsIgnoreCase(this.peran);
        setTitle(admin ? "Ajukan Tanda Tangan" : "Periksa & Tandatangani");

        signaturePad = new SignaturePad();
        signaturePad.setName("ttd_canvas");

        setLayout(new BorderLayout(12, 12));
        getContentPane().setBackground(NeoBrutalTheme.BG);
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel header = new JPanel(new BorderLayout(0, 2));
        header.setOpaque(false);
        JLabel kicker = NeoFormStyle.section(
                admin ? "PENGAJUAN TANDA TANGAN" : "PERIKSA LAPORAN");
        kicker.setName("ttd_peran");
        header.add(kicker, BorderLayout.NORTH);
        JLabel judul = new JLabel(admin ? "Ajukan Tanda Tangan" : "Periksa & Tandatangani");
        judul.setName("ttd_judul");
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
        tambahBaris(card, admin ? "Admin" : "Pimpinan", nama);

        JPanel tengah = new JPanel(new BorderLayout(0, 10));
        tengah.setOpaque(false);
        tengah.add(card, BorderLayout.NORTH);
        tengah.add(buildCanvasPanel(), BorderLayout.CENTER);
        add(tengah, BorderLayout.CENTER);

        JPanel bawah = new JPanel(new BorderLayout(8, 8));
        bawah.setOpaque(false);

        JLabel warning = new JLabel(admin
                ? "<html>Tanda tangan Admin akan ditempel di blok kiri PDF dan dikirim ke Pimpinan untuk disetujui.</html>"
                : "<html>Tanda tangan akan ditempel di PDF dan arsip tidak bisa diubah setelah disetujui.</html>");
        warning.setFont(NeoBrutalTheme.body(Font.PLAIN, 11));
        warning.setForeground(NeoBrutalTheme.BRAND_MAROON);
        warning.setBorder(BorderFactory.createEmptyBorder(0, 4, 4, 4));
        bawah.add(warning, BorderLayout.NORTH);

        JPanel aksi = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        aksi.setOpaque(false);
        JButton btnBatal = NeoFormStyle.button("Batal", null, NeoBrutalTheme.SECONDARY);
        btnBatal.setName("ttd_batal");
        btnBatal.addActionListener(e -> dispose());
        JButton btnSetuju = NeoFormStyle.button(
                admin ? "Ajukan" : "Tandatangani", null, NeoBrutalTheme.SUCCESS);
        btnSetuju.setName("ttd_setuju");
        btnSetuju.addActionListener(e -> konfirmasiTandaTangan());
        aksi.add(btnBatal);
        aksi.add(btnSetuju);
        bawah.add(aksi, BorderLayout.SOUTH);

        add(bawah, BorderLayout.SOUTH);

        pack();
        setSize(620, Math.max(640, getHeight()));
        setMinimumSize(new Dimension(520, 560));
        setLocationRelativeTo(owner);
    }

    private JPanel buildCanvasPanel() {
        JPanel wrap = new JPanel(new BorderLayout(0, 6));
        wrap.setOpaque(false);

        JPanel alat = new JPanel(new BorderLayout(0, 4));
        alat.setOpaque(false);

        JPanel barisWarna = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        barisWarna.setOpaque(false);
        barisWarna.add(NeoFormStyle.label("Warna:"));
        barisWarna.add(tombolWarna("ttd_warna_hitam", NeoBrutalTheme.INK, "Hitam"));
        barisWarna.add(tombolWarna("ttd_warna_biru", PEN_BIRU, "Biru"));
        barisWarna.add(tombolWarna("ttd_warna_merah", NeoBrutalTheme.BRAND_MAROON, "Merah"));
        barisWarna.add(javax.swing.Box.createHorizontalStrut(10));
        barisWarna.add(NeoFormStyle.label("Tebal:"));
        JSpinner spinTebal = new JSpinner(new SpinnerNumberModel(3, 1, 8, 1));
        spinTebal.setName("ttd_tebal");
        spinTebal.setPreferredSize(new Dimension(58, 26));
        spinTebal.addChangeListener(e ->
                signaturePad.setPenWidth((Integer) spinTebal.getValue()));
        barisWarna.add(spinTebal);

        JPanel barisAksi = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        barisAksi.setOpaque(false);
        JButton btnHapus = NeoFormStyle.button("Hapus", null, NeoBrutalTheme.WARNING);
        btnHapus.setName("ttd_hapus");
        btnHapus.addActionListener(e -> signaturePad.clear());
        JButton btnUndo = NeoFormStyle.button("Urungkan", null, NeoBrutalTheme.SECONDARY);
        btnUndo.setName("ttd_urungkan");
        btnUndo.addActionListener(e -> signaturePad.undo());
        barisAksi.add(btnHapus);
        barisAksi.add(btnUndo);

        alat.add(barisWarna, BorderLayout.NORTH);
        alat.add(barisAksi, BorderLayout.SOUTH);

        signaturePad.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(NeoBrutalTheme.INK, 2),
                BorderFactory.createEmptyBorder(1, 1, 1, 1)));

        wrap.add(alat, BorderLayout.NORTH);
        wrap.add(signaturePad, BorderLayout.CENTER);
        return wrap;
    }

    private JButton tombolWarna(String name, Color color, String tooltip) {
        JButton button = new JButton();
        button.setName(name);
        button.setToolTipText(tooltip);
        button.setPreferredSize(new Dimension(28, 28));
        button.setBackground(color);
        button.setOpaque(true);
        button.setBorder(BorderFactory.createLineBorder(NeoBrutalTheme.INK, 2));
        button.addActionListener(e -> signaturePad.setPenColor(color));
        return button;
    }

    private void konfirmasiTandaTangan() {
        if (signaturePad.isEmpty()) {
            int pilih = JOptionPane.showConfirmDialog(this,
                    "Tanda tangan masih kosong. Tetap tandatangani?",
                    "Tanda Tangan Kosong", JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (pilih != JOptionPane.YES_OPTION) {
                return;
            }
        }
        ttdPng = signaturePad.toPngBytes();
        disetujui = true;
        dispose();
    }

    public boolean disetujui() {
        return disetujui;
    }

    public String getPeran() {
        return peran;
    }

    /**
     * @return PNG tanda tangan yang digambar, atau null bila canvas kosong.
     */
    public byte[] getTtdPng() {
        return ttdPng;
    }

    public SignaturePad getSignaturePad() {
        return signaturePad;
    }

    private void tambahBaris(JPanel card, String label, String nilai) {
        JLabel l = NeoFormStyle.label(label);
        JLabel v = new JLabel(nilai == null || nilai.isBlank() ? "-" : nilai);
        v.setFont(NeoBrutalTheme.body(Font.BOLD, 12));
        v.setForeground(NeoBrutalTheme.INK);
        card.add(l);
        card.add(v);
    }
}
