package L14;

import de.thws.L14.Strecke;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StreckeTest {
    @Test
    public void testReihenflgeUmkehren(){
        Strecke strecke = new Strecke(10,3);
        assertEquals(3, strecke.getA());
        assertEquals(10, strecke.getB());
    }
    @Test
    public void testKeineUeberschneidung(){
        Strecke strecke1 = new Strecke(1,3);
        Strecke strecke2 = new Strecke(3,5);
        assertFalse(strecke1.uberschneidet(strecke2));
    }
    @Test
    public void testUeberschneidung2(){
        Strecke strecke1 = new Strecke(1,4);
        Strecke strecke2 = new Strecke(3,5);
        assertTrue(strecke1.uberschneidet(strecke2));
    }
    @Test
    public void testToStringEinPunkt() {
        Strecke s = new Strecke(5, 5);
        assertEquals("5", s.toString());
    }

    @Test
    public void testToStringMehrereStriche() {
        Strecke s = new Strecke(2, 5);
        assertEquals("2--5", s.toString());
    }

}
