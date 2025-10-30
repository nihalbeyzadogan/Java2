package L14;

import de.thws.L14.Kugelvolumen;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class KugelvolumenTest {

    @Test
    public void testRadiusZero() {

        assertEquals(1.0, Kugelvolumen.berechneKugelvolumen(0), 0.0001);
    }

    @Test
    public void testRadiusOne() {

        assertEquals(4.141592653589793, Kugelvolumen.berechneKugelvolumen(1), 0.0001);
    }

    @Test
    public void testRadiusFive() {

        assertEquals(393.69908169872417, Kugelvolumen.berechneKugelvolumen(5), 0.0001);
    }

    @Test
    public void testNegativeRadius() {
        assertThrows(IllegalArgumentException.class, () -> {
            Kugelvolumen.berechneKugelvolumen(-1);
        });
    }

}
