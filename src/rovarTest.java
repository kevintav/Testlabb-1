import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

class rovarTest {
    private static String low_con = "bcdfghjklmnrstvwxz";
    private static String upp_con = "BCDFGHJKLNPRSTVWXZ";

    private rovar rovar;

    @BeforeEach
    void setUp() {
        rovar = new rovar();
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void enrovUpperAndLower() {
        String actual = "abcde";
        String expected = "abobcocdode";
        Assertions.assertEquals(expected, rovar.enrov(actual));
    }

    @Test
    void enrovSpecialCharacters() {
        String specialChars = "!”#€%&/()=?)";
        Assertions.assertEquals(specialChars, rovar.enrov(specialChars));
    }

    @Test
    void enrovEmptyAndNull() {
        Assertions.assertEquals("", rovar.enrov(""));
        Assertions.assertNull(rovar.enrov(null));
    }

    @Test
    void derovAllUpperAndLowerConsonants() {
        String expected = "abcde";
        String actual = "abobcocdode";
        Assertions.assertEquals(expected, rovar.derov(actual));
    }

    @Test
    void derovSpecialCharacters() {
        String specialChars = "!”#€%&/()=?)";
        Assertions.assertEquals(specialChars, rovar.derov(specialChars));
    }

    @Test
    void derovEmptyAndNull() {
        Assertions.assertEquals("", rovar.derov(""));
        Assertions.assertNull(rovar.derov(null));
    }
}