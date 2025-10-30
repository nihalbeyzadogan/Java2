package GBT_Frage;

import GBT_Fragen.L15.FahrkartenAutomat.Einzelfahrkarte;
import GBT_Fragen.L15.FahrkartenAutomat.Fahrkarte;
import GBT_Fragen.L15.FahrkartenAutomat.Tageskarte;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FahrkarteTest {

    @Test
    public void testKarte(){
        Einzelfahrkarte ek = new Einzelfahrkarte("Würzburg");
        Tageskarte tk = new Tageskarte("Würzburg");
        Fahrkarte k = new Einzelfahrkarte("Bamberg");

        assertEquals(2.80,ek.berechnePreis());
        assertEquals(5.00,tk.berechnePreis());
        assertEquals(2.80,k.berechnePreis());
    }
}
