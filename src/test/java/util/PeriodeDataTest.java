package util;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PeriodeDataTest {

    @Test
    void monthBoundaries() {
        LocalDate acuan = LocalDate.of(2026, 11, 11);
        assertEquals(LocalDate.of(2026, 11, 1), PeriodeData.awalBulan(acuan));
        assertEquals(LocalDate.of(2026, 11, 30), PeriodeData.akhirBulan(acuan));
    }

    @Test
    void februaryLeapYearBoundary() {
        LocalDate acuan = LocalDate.of(2028, 2, 10);
        assertEquals(LocalDate.of(2028, 2, 29), PeriodeData.akhirBulan(acuan));
    }

    @Test
    void labelUsesIndonesianMonth() {
        assertEquals("November 2026",
                PeriodeData.labelBulan(LocalDate.of(2026, 11, 11)));
    }
}
