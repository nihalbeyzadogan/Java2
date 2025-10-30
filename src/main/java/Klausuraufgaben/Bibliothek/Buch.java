package Klausuraufgaben.Bibliothek;

public class Buch {
    protected String name;
    protected String autor;
    protected String verlag;
    protected int preisInCents;
    protected int seitenzahl;
    protected String reihe; // NEU

    public Buch(String name, String autor, String verlag, int preisInCents, int seitenzahl) {
        this.name = name;
        this.autor = autor;
        this.verlag = verlag;
        this.preisInCents = preisInCents;
        this.seitenzahl = seitenzahl;
    }

    public void setReihe(String reihe) {
        this.reihe = reihe;
    }

    public String getReihe() {
        return reihe;
    }

    public String getName() {
        return name;
    }

    public String getAutor() {
        return autor;
    }

}

