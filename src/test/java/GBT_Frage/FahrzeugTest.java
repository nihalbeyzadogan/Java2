package GBT_Frage;

import GBT_Fragen.L15.Fahrzeug.Auto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FahrzeugTest {

    @Test
    public void testRichtig(){
        assertEquals("Ein Auto der Marke BMW", new Auto("BMW").beschreibe());
    }
}
