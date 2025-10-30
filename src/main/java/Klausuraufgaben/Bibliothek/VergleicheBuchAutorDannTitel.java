package Klausuraufgaben.Bibliothek;

import java.util.Comparator;

public class VergleicheBuchAutorDannTitel implements Comparator<Buch> {

    @Override
    public int compare(Buch b1, Buch b2) {
        int autorVergleich = b1.getAutor().compareToIgnoreCase(b2.getAutor());
        if (autorVergleich != 0) {
            return autorVergleich;
        }
        return b1.getName().compareToIgnoreCase(b2.getName());
    }
}
