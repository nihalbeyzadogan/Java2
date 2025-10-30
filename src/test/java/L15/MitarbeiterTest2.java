package L15;

import de.thws.L15.Ableitungsleiter;
import de.thws.L15.Ableitungsleiter2;
import de.thws.L15.Angesteller2;
import de.thws.L15.Angestellter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MitarbeiterTest2 {

    @Test
    public void test() {
        Angesteller2 ang = new Angesteller2("Beyza", "Dogan", "A91" , 3000 , 2002  );
        assertEquals(3000.0, ang.berechneGehalt(), 0.001);
    }

    @Test
    public void testGehaltAbteilungsleiter(){
        Ableitungsleiter2 leiter = new Ableitungsleiter2("Sebnem", "Ozbakir" , "L01", 4000, 2002);
        assertEquals(8000.0, leiter.berechneGehalt(), 0.001);
    }
    @Test
    public void testBefoerdernErhoehtGehaltsfaktor(){
        Angestellter angestellter = new Angestellter("Duru", "Cesur" , "A92" , 2000 , 2001  );
        Ableitungsleiter ableitungsleiter = new Ableitungsleiter("Bilge", "Bayburt" , "L02" , 3000 , 2000  );
        ableitungsleiter.befoerdern(angestellter);
        assertEquals(2.1, angestellter.getGehaltsfaktor(), 0.001);
        assertEquals(4200.0, angestellter.berechneGehalt(), 0.001);
    }
}
