package Klausuraufgaben.Fahrzeuge;

import java.util.ArrayList;
import java.util.List;

public abstract class Fahrzeug {
    protected List<Fahrt> fahrten = new ArrayList<>();

    public void addFahrt(Fahrt fahrt) {
        fahrten.add(fahrt);
    }
    public List<Fahrt> getFahrten() {
        return fahrten;
    }
    public abstract double berechneEntgelt(Fahrt fahrt);
}
