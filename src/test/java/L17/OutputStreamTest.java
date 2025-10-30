package L17;

import de.thws.L17.OutputStream;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.fail;

public class OutputStreamTest {

    @Test
    public void testWriteWithNullArray() {
        try {
            OutputStream os = new OutputStream();
            os.write(null, 0, 1);
            fail("NullPointerException erwartet.");
        } catch (IOException e) {
            fail("Unerwartete IOException.");
        }catch (NullPointerException e) {
            // immer grün
        }
    }

    @Test
    public void testWriteWithNegativeOffset() {
        try {
            OutputStream os = new OutputStream();
            os.write(new byte[10], -1, 5);
            fail("IndexOutOfBoundsException erwartet.");
        } catch (IOException e) {
            fail("Unerwartete IOException.");
        } catch (IndexOutOfBoundsException e) {

        }
    }

    @Test
    public void testWriteWithInvalidLength() {
        try {
            OutputStream os = new OutputStream();
            os.write(new byte[10], 5, 10);
            fail("IndexOutOfBoundsException erwartet.");
        }catch (IOException e) {
            fail("Unerwartete IOException.");
        } catch (IndexOutOfBoundsException e) {

        }
    }
}
