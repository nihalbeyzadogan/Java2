package Klausuraufgaben.Bibliothek;

public class GebundenesBuch extends Buch implements IBuch {

    public GebundenesBuch(String name, String autor, String verlag, int preisInCents, int seitenzahl) {
        super(name, autor, verlag, preisInCents, seitenzahl);
    }

    public String getVerlag() {
        return verlag;
    }

    public int getPreisInCents() {
        return preisInCents;
    }
}
