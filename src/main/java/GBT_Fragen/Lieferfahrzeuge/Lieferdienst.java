package GBT_Fragen.Lieferfahrzeuge;

import java.util.ArrayList;
import java.util.List;

public class Lieferdienst {
    private List<Lieferfahrzeug> fahrzeuge = new ArrayList<>();

    public void addFahrzeug(Lieferfahrzeug f) {
        fahrzeuge.add(f);
    }

    public double berechneGesamtkosten(int km, double gewicht) {
        double summe = 0;
        for (Lieferfahrzeug f : fahrzeuge) {
            double kosten = f.berechneLieferkosten(km, gewicht);
            if (kosten >= 0) {
                summe += kosten;
            }
        }
        return summe;
    }
}

