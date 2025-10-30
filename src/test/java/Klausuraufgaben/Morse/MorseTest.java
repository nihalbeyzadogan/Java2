package Klausuraufgaben.Morse;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MorseTest {

    @Test
    public void testMorse(){
        Morse morse =new Morse();
        String expected = "−.-. .- -";
        String actual = morse.zeichenketteToMorse("CAT");
        assertEquals(expected,actual);
    }
}
