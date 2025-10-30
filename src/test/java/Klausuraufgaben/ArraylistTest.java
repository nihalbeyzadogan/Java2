package Klausuraufgaben;

import Klausuraufgaben.ArrayList.MeineListe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArraylistTest {

    MeineListe<String> bdi;

    @BeforeEach
    public void setUp(){
        bdi= new MeineListe<>(List.of("a","b"));
    }

    @Test
    public void testException(){
        assertThrows(UnsupportedOperationException.class, () -> bdi.add("z"));
    }
}
