package GBT_Frage;

import GBT_Fragen.L14.AlterChecker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class AlterCheckerTest {
    @Test
    public void testRichtig() {
        AlterChecker.pruefe(25); // sadece çağırılır, exception atmaması beklenir
    }

    @Test
    public void testNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            AlterChecker.pruefe(-5);
        });

    }
  @Test
    public void testZuGross() {
        assertThrows(IllegalArgumentException.class, () -> {
            AlterChecker.pruefe(130);
        });

    }

}
