package L14;

import de.thws.L14.Punkt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PunktTest2 {

    @Test
    public void negativeTest() {
        Punkt p = new Punkt();
        assertThrows(IllegalArgumentException.class, () -> p.versciebePunkt(-5, -1));
    }

    @Test
    public void xygrösserTest(){
        Punkt p = new Punkt();
        assertThrows(IllegalArgumentException.class, () -> p.versciebePunkt(1921, 1081));
    }

    @Test
    public void richtigeKoordinatTest(){
        Punkt p = new Punkt();
        p.versciebePunkt(192, 19);
    }
    }
