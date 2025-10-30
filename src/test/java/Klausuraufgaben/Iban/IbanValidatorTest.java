package Klausuraufgaben.Iban;

import Klausuraufgaben.IBAN.FalscheIBANException;
import Klausuraufgaben.IBAN.IbanValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class IbanValidatorTest {
    @Test
    public void testGueltigeIbansWerfenKeineException() {
        assertDoesNotThrow(() -> IbanValidator.checkIban("DE89370400440532013000"));
        assertDoesNotThrow(() -> IbanValidator.checkIban("DE21301204000000BY15228"));
    }

    @Test
    public void testUngueltigeIbansWerfenException() {
        assertThrows(FalscheIBANException.class,
                () -> IbanValidator.checkIban("FR89370400440532013000"));  // Falscher Länder-Code

        assertThrows(FalscheIBANException.class,
                () -> IbanValidator.checkIban("DE89"));  // Zu kurz

        assertThrows(FalscheIBANException.class,
                () -> IbanValidator.checkIban("DE89!@#AB*&()ABCD!@1234"));  // Sonderzeichen
    }


}
