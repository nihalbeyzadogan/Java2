package Klausuraufgaben.Fahrzeuge;

import java.util.List;

public class Umsatzberechner {
    public double berechneGesamtumsatz(List<Fahrzeug> fahrzeug) {
        double summe = 0;

        for (Fahrzeug f : fahrzeug) {
            for (Fahrt fa : f.getFahrten()){
                summe += f.berechneEntgelt(fa);
            }
        }
        return summe;
    }
    public double berechneElektroumsatz(List<Fahrzeug> fahrzeuge) {
        double summe = 0;

        for (Fahrzeug f : fahrzeuge) {
            if (f instanceof Elektrofahrzeug) {
                for (Fahrt fa : f.getFahrten()) {
                    summe += f.berechneEntgelt(fa);
                }
            }
        }
        return summe;
    }

}
