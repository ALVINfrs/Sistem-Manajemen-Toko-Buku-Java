package util;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SesiRoleTest {

    @AfterEach
    void reset() {
        Sesi.clear();
    }

    @Test
    void pimpinanCanSeeAllReportsAndSign() {
        Sesi.role = "Pimpinan";
        assertTrue(Sesi.isPimpinan());
        assertFalse(Sesi.isAdmin());
        assertTrue(Sesi.bisaLihatSemuaLaporan());
        assertTrue(Sesi.bisaTandaTangan());
        assertFalse(Sesi.bisaMengajukanTtd());
        assertTrue(Sesi.bisaMenyetujuiTtd());
    }

    @Test
    void adminCanSeeAllReportsButCannotSign() {
        Sesi.role = "Admin";
        assertFalse(Sesi.isPimpinan());
        assertTrue(Sesi.bisaLihatSemuaLaporan());
        assertFalse(Sesi.bisaTandaTangan());
        assertTrue(Sesi.bisaMengajukanTtd());
        assertFalse(Sesi.bisaMenyetujuiTtd());
    }

    @Test
    void kasirCannotSeeAllReportsOrSign() {
        Sesi.role = "Kasir";
        assertFalse(Sesi.isPimpinan());
        assertFalse(Sesi.bisaLihatSemuaLaporan());
        assertFalse(Sesi.bisaTandaTangan());
        assertFalse(Sesi.bisaMengajukanTtd());
        assertFalse(Sesi.bisaMenyetujuiTtd());
    }
}
