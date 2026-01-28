import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DMSConversionTest {
    DMSConversion convert;

    @BeforeEach
    void setUp() {
        convert = new DMSConversion();
    }

    @AfterEach
    void tearDown() {
    }

    // ---- Degrees Minutes Seconds to decimal seconds

    @Test
    void dmsToDecimalSecondsZero() {
        assertEquals(0.0, convert.dmsToDecimalSeconds(0, 0, 0));
    }

    @Test
    void dmsToDecimalSeconds() {
        assertEquals(15.254166666666666,convert.dmsToDecimalSeconds(15,15,15));
    }

    @Test
    void dmsToDecimalSecondsUpperBounds() {
        assertEquals(359.99972222222226, convert.dmsToDecimalSeconds(359, 59, 59));
    }

    // ---- Decimal Seconds to Degrees Minutes Seconds

    @Test
    void decimalToDMSZero() {
        assertArrayEquals(new int[]{0, 0, 0}, convert.decimalToDMS(0.0));
    }

    @Test
    void decimalToDMS() {
        int[] dms = convert.decimalToDMS(15.25416667);
        assertEquals(15, dms[0]);
        assertEquals(15, dms[1]);
        assertEquals(15, dms[2]);
    }

    @Test
    void decimalToDMSNoMinOrSec() {
        assertArrayEquals(new int[]{30, 0, 0}, convert.decimalToDMS(30.0));
    }
}