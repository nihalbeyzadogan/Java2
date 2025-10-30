package L14;

import de.thws.L14.Kugelvolumen;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class KugelvolumenTest2 {

    @Test
    public void testNegativ() {
        assertThrows(IllegalArgumentException.class, () -> Kugelvolumen.berechneKugelvolumen(-1));
    }

    @Test
    public void testPozitiv() {
        assertEquals(1.0, Kugelvolumen.berechneKugelvolumen(0));
        assertEquals(4.141592653589793, Kugelvolumen.berechneKugelvolumen(1));
        assertEquals(393.69908169872417, Kugelvolumen.berechneKugelvolumen(5));
    }

}
