package GBT_Frage;

import GBT_Fragen.L14.EmailValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EmailTest {

    @Test
    public void testMitAt(){
        assertTrue(EmailValidator.isValid("user@mail.com"));
    }

    @Test
    public void testOhneAt(){
        assertFalse(EmailValidator.isValid("usermail.com"));
    }

    @Test
    public void testOhnePunkt(){
        assertFalse(EmailValidator.isValid("user@mailcom"));
    }

}
