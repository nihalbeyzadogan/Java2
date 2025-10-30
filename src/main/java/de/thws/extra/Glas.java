package de.thws.extra;

public class Glas {
    private boolean zerbrochen;

    //Konstuktor
    public Glas() {
        zerbrochen = false;
    }


    public boolean isZerbrochen() {
        return zerbrochen;

    }
    public void zerbreche() {
        zerbrochen = true;
    }
}
