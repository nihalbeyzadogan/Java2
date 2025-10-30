package de.thws.L15;

public class Angestellter {
    private String vorname;
    private String nachname;
    private String id;
    private double grundgehalt;
    private double gehaltsfaktor;
    private int datum;

    public Angestellter(String nachname, String vorname, String id, double grundgehalt, int datum) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.id = id;
        this.grundgehalt = grundgehalt;
        this.gehaltsfaktor= 1.0;
        this.datum = datum;
    }

    public double berechneGehalt() {

        return grundgehalt * gehaltsfaktor;
    }

    public double getGehaltsfaktor() {

        return gehaltsfaktor;
    }

    public void setGehaltsfaktor(double faktor) {

        this.gehaltsfaktor = faktor;
    }

    public String getName() {

        return vorname + " " + nachname;
    }
}
