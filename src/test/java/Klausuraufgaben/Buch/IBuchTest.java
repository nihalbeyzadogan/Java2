import Klausuraufgaben.Bibliothek.GebundenesBuch;
import Klausuraufgaben.Bibliothek.Hoerbuch;
import Klausuraufgaben.Bibliothek.IBuch;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IBuchTest {

    @Test
    public void testGebundenesBuchInterface() {
        IBuch buch = new GebundenesBuch("Der Steppenwolf", "Hermann Hesse", "Suhrkamp", 1200, 200);
        assertEquals("Der Steppenwolf", buch.getName());
        assertEquals("Hermann Hesse", buch.getAutor());
        assertEquals(1200, buch.getPreisInCents());
    }

    @Test
    public void testHoerbuchInterface() {
        IBuch buch = new Hoerbuch("Der Hobbit", "Tolkien", "Klett-Cotta", 1500, "Gert Westphal", 300);
        assertEquals("Der Hobbit", buch.getName());
        assertEquals("Tolkien", buch.getAutor());
        assertEquals("Klett-Cotta", buch.getVerlag());
        assertEquals(1500, buch.getPreisInCents());
    }
}
