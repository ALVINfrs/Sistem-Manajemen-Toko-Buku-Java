package util;
import model.User;
public class Sesi {
    public static User userLogin;
    public static String role;
    public static void clear() { userLogin = null; role = null; }
    public static boolean isAdmin() {
        return role != null && ("admin".equalsIgnoreCase(role) || "administrator".equalsIgnoreCase(role));
    }
    public static boolean isPimpinan() {
        return role != null && "pimpinan".equalsIgnoreCase(role);
    }
    public static boolean bisaLihatSemuaLaporan() {
        return isAdmin() || isPimpinan();
    }
    public static boolean bisaTandaTangan() {
        return isPimpinan();
    }
    public static boolean bisaMengajukanTtd() {
        return isAdmin();
    }
    public static boolean bisaMenyetujuiTtd() {
        return isPimpinan();
    }
}
