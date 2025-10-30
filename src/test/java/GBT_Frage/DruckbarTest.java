package GBT_Frage;

import GBT_Fragen.L16.Etikett;
import GBT_Fragen.L16.Rechnung;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DruckbarTest {

    @Test
    public void testDruckAusgabe() {
        // Konsol çıktısını yakala
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        // Nesneler
        Etikett e = new Etikett("be");
        Rechnung r = new Rechnung();

        e.drucke();
        assertEquals("Etikett: be\n", out.toString());

        out.reset(); // buffer'ı temizle

        r.drucke();
        assertEquals("Rechnung wird gedruckt.\n", out.toString());
    }
}
