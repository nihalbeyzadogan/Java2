package L15;

import de.thws.L15.MultipleChoiseFrage2;
import de.thws.L15.QuizFrage2;
import de.thws.L15.TextFrage2;
import org.junit.jupiter.api.Test;

public class FrageTest2 {

    @Test
    public void testTextFrage() {
        QuizFrage2 frage = new TextFrage2("Was ist die Hauptstadt von DEutschland?");

        frage.printFrage();
    }

    @Test
    public void testMultipleChoiseFrage() {
        QuizFrage2 frage = new MultipleChoiseFrage2("Wie viele Protonen hat ein Wasserstoff-Atom?", new String[]{"0","1","2","3"} );

        frage.printFrage();
    }
}
