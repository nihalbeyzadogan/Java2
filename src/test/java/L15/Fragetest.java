package L15;

import de.thws.L15.Multiplechoisefrage;
import de.thws.L15.QuizFrage;
import de.thws.L15.Textfrage;
import org.junit.jupiter.api.Test;

public class Fragetest {
    @Test
    public void testTextfrage() {
        QuizFrage frage = new Textfrage("Was ist die Hauptstadt von Deutschland?");

        frage.formatieren();
    }

    @Test
    public void testMultipleChoice() {
        QuizFrage frage = new Multiplechoisefrage("Wie viele Protonen hat ein Wasserstoff-Atom?", new String[]{"0", "1", "2", "3"});

        frage.formatieren();
    }
}
