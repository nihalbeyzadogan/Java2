package L14;

import de.thws.L14.Adresse;
import de.thws.L14.Person;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class PersonTest {

    @Test
    public void testGueltigePerson() {
        Adresse adresse = new Adresse("Mainstraße", "5A", "97070", "Würzburg");
        Person person = new Person("Anna", "Müller", adresse);
    }


    @Test
    public void testVornameKlein() {
        Adresse adresse = new Adresse("Mainstraße", "5A", "97070", "Würzburg");
        assertThrows(IllegalArgumentException.class, () -> {
            new Person("anna", "Müller", adresse);
        });
    }

    @Test
    public void testStrasseKlein() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Adresse("mainstraße", "5A", "97070", "Würzburg");
        });
    }

    @Test
    public void testOrtKlein() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Adresse("Mainstraße", "5A", "97070", "würzburg");
        });
    }

    @Test
    public void testHausnummerOhneZahlAmAnfang() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Adresse("Mainstraße", "A5", "97070", "Würzburg");
        });
    }
}
