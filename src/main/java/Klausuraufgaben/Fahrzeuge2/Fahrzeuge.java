package Klausuraufgaben.Fahrzeuge2;

import java.util.ArrayList;
import java.util.List;

public abstract class Fahrzeuge {
    List<Fahrt> farten = new ArrayList<>();

    public void fuegeFahrt(Fahrt f){
        farten.add(f);
    }

    public abstract double berechneEntgelt(Fahrt f);
}
