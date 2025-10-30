package L14;

import de.thws.L14.Adresse2;
import de.thws.L14.Person2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class PersonTest2 {

    @Test
    public void testGueltigePerson() {
        Adresse2 adresse = new Adresse2("Mainstraße", "5A", "97070", "Würzburg");
        Person2 person = new Person2("Anna", "Müller", adresse);
    }


    @Test
    public void testVornameKlein() {
        Adresse2 adresse = new Adresse2("Mainstraße", "5A", "97070", "Würzburg");
        assertThrows(IllegalArgumentException.class, () -> {
            new Person2("anna", "Müller", adresse);
        });
    }

    @Test
    public void testStrasseKlein() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Adresse2("mainstraße", "5A", "97070", "Würzburg");
        });
    }

    @Test
    public void testOrtKlein() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Adresse2("Mainstraße", "5A", "97070", "würzburg");
        });
    }

    @Test
    public void testHausnummerOhneZahlAmAnfang() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Adresse2("Mainstraße", "A5", "97070", "Würzburg");
        });
    }
}

