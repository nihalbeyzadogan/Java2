package L15;

import de.thws.L15.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersonTest2 {

    @Test
    public void test() {
        Person2[] person = new Person2[100];
        for (int i = 0; i < person.length; i++) {
            if (i % 2 == 0) {
                person[i] = new Student2("Prog");
            }else{
                person[i] =  new Professor2("Programmieren");
            }
        }
        for (int i = 0; i < person.length; i++) {
            for (int j = 0; j < 1; j++) {
                person[i].gibTaetigkeitAus();
            }
        }
        assertTrue(person[0] instanceof Student2);
        assertTrue(person[1] instanceof Professor2);
    }
}
