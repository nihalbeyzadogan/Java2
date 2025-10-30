package L14;

import de.thws.L14.Punkt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class PunktTest {

    @Test
    public void testGueltigeKoordinaten(){
        Punkt p =new Punkt();
        p.versciebePunkt(100,200);
    }

    @Test
    public void testNegativeX(){
        Punkt p =new Punkt();
        assertThrows(IllegalArgumentException.class, () -> {p.versciebePunkt(-1,100);});
    }

    @Test
    public void testNegativeY(){
        Punkt p = new Punkt();
        assertThrows(IllegalArgumentException.class, () -> {p.versciebePunkt(100,-1);});
    }

    @Test
    public void testXGroesserAls1920(){
        Punkt p =new Punkt();
        assertThrows(IllegalArgumentException.class, () -> {p.versciebePunkt(1921,100);});
    }

    @Test
    public void testYGroesserAls1080(){
        Punkt p =new Punkt();
        assertThrows(IllegalArgumentException.class, () -> {p.versciebePunkt(100,1081);});
    }
}
