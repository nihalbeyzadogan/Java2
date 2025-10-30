package L14;

import de.thws.L14.Strecke2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StreckeTest2 {

    @Test
    public void testReihenflgeUmkehren(){
        Strecke2 strecke = new Strecke2(10,3);
        assertEquals(3, strecke.getA());
        assertEquals(10, strecke.getB());
    }
    @Test
    public void testKeineUeberschneidung(){
        Strecke2 strecke1 = new Strecke2(1,3);
        Strecke2 strecke2 = new Strecke2(3,5);
        assertFalse(strecke1.uberschneiden(strecke2));
    }
    @Test
    public void testUeberschneidung2(){
        Strecke2 strecke1 = new Strecke2(1,4);
        Strecke2 strecke2 = new Strecke2(3,5);
        assertTrue(strecke1.uberschneiden(strecke2));
    }
    @Test
    public void testToStringEinPunkt() {
        Strecke2 s = new Strecke2(5, 5);
        assertEquals("5", s.toString());
    }

    @Test
    public void testToStringMehrereStriche() {
        Strecke2 s = new Strecke2(2, 5);
        assertEquals("2--5", s.toString());
    }

}
