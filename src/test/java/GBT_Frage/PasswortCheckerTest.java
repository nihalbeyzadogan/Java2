package GBT_Frage;

import GBT_Fragen.L14.PasswortChecker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PasswortCheckerTest {

    @Test
    public void testZiffern(){
        assertTrue(PasswortChecker.nurZiffern("12345"));
    }

    @Test
    public void testZiffernmitBuchstabe(){
        assertFalse(PasswortChecker.nurZiffern("12a45"));
    }

    @Test
    public void testLeer(){
        assertFalse(PasswortChecker.nurZiffern(""));
    }

}
