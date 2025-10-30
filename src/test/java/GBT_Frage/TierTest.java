package GBT_Frage;

import GBT_Fragen.L15.Tier.Hund;
import GBT_Fragen.L15.Tier.Katze;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TierTest {

    @Test
    public void testWuff(){
        assertEquals("Wuff", new Hund("Bello").gibLaut());
    }

    @Test
    public void testMiau(){
        assertEquals("Miau", new Katze("Minka").gibLaut());
    }
}
