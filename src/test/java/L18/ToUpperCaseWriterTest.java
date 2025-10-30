package L18;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class ToUpperCaseWriterTest {

  public void testChar(String expected, char c) {
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
    try (L18.u3.ToUpperCaseWriter writer = new L18.u3.ToUpperCaseWriter(new OutputStreamWriter(baos))) {
      writer.write(c);
      writer.flush();
    } catch (IOException e) {
      fail("IOException: " + e.getMessage());
    }
    assertEquals(expected, baos.toString());
  }

  @Test
  public void testLowerCaseA() {
    testChar("A", 'a');
  }

  @Test
  public void testNumberOne() {
    testChar("1", '1');
  }

  @Test
  public void testAllAlphabeticChar() {
    for (char c = 'a'; c <= 'z'; c++) {
      testChar(String.valueOf(Character.toUpperCase(c)), c);
    }
  }

  @Test
  public void testAllNonalphabeticChar() {
    for (int i = 0; i < 128; i++) {
      char c = (char) i;
      if (!Character.isLetter(c)) {
        testChar(String.valueOf(c), c);
      }
    }
  }
}
