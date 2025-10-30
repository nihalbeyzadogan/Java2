package extra;

import de.thws.extra.Glas;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class GlasTest {
    private Glas g;
    public GlasTest() {

    }

    @Test
    public void testNichtZerbrochen() {
        Glas g = new Glas();
        assertTrue(!g.isZerbrochen());

    }

    @Test
    public void testZerbrochen() {
        Glas g = new Glas();
        g.zerbreche();
        assertTrue(g.isZerbrochen());
    }
}
