package GBT_Fragen.L15.Fahrzeug;

public class Fahrzeug {
    protected String marke;

    public Fahrzeug(String marke) {
        this.marke = marke;
    }

    public String beschreibe() {
        return "Ein Fahrzeug von Marke " + marke;
    }
}