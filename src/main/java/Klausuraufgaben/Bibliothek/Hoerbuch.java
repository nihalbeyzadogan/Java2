package Klausuraufgaben.Bibliothek;

public class Hoerbuch extends Buch implements IBuch {
    private String sprecher;
    private int dauerInMinuten;

    public Hoerbuch(String name, String autor, String verlag, int preisInCents, String sprecher, int dauerInMinuten) {
        super(name, autor, verlag, preisInCents, 0); // Seitenzahl nicht relevant
        this.sprecher = sprecher;
        this.dauerInMinuten = dauerInMinuten;
    }

    public String getSprecher() {
        return sprecher;
    }

    public int getDauerInMinuten() {
        return dauerInMinuten;
    }

    public String getVerlag() {
        return verlag;
    }

    public int getPreisInCents() {
        return preisInCents;
    }

}

