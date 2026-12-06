package util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import koneksi.Koneksi;

/**
 * Menentukan bulan data terakhir yang memiliki transaksi.
 * Dipakai dashboard, daftar pending, dan lonceng Pimpinan agar tidak
 * menampilkan nol hanya karena bulan kalender berjalan belum ada data.
 */
public class PeriodeData {

    private static final String SQL =
            "SELECT MAX(tanggal) FROM ("
            + "SELECT MAX(tanggal) AS tanggal FROM penjualan "
            + "UNION ALL SELECT MAX(tanggal) FROM pembelian "
            + "UNION ALL SELECT MAX(tanggal) FROM retur"
            + ") t";

    public static LocalDate tanggalTerakhir() {
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(SQL);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                java.sql.Date tanggal = rs.getDate(1);
                if (tanggal != null) {
                    return tanggal.toLocalDate();
                }
            }
        } catch (SQLException e) {
            // Database kosong/tidak tersedia: pakai hari ini agar UI tetap hidup.
        }
        return LocalDate.now();
    }

    public static LocalDate awalBulanAktif() {
        return awalBulan(tanggalTerakhir());
    }

    public static LocalDate akhirBulanAktif() {
        return akhirBulan(tanggalTerakhir());
    }

    public static LocalDate awalBulan(LocalDate acuan) {
        return acuan.withDayOfMonth(1);
    }

    public static LocalDate akhirBulan(LocalDate acuan) {
        return acuan.withDayOfMonth(acuan.lengthOfMonth());
    }

    public static String labelBulan(LocalDate acuan) {
        return acuan.format(DateTimeFormatter.ofPattern("MMMM yyyy",
                new Locale("id", "ID")));
    }

    public static String labelBulanAktif() {
        return labelBulan(tanggalTerakhir());
    }
}
