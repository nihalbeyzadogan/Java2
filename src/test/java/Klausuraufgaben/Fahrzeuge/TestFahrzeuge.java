package Klausuraufgaben.Fahrzeuge;

import java.util.List;

public class TestFahrzeuge {public static void main(String[] args) {

    Fahrrad fahrrad = new Fahrrad();
    fahrrad.addFahrt(new Fahrt(0, 20)); // 20 min * 0.125 = 2.5 €

    Motorroller roller = new Motorroller();
    roller.addFahrt(new Fahrt(10, 0)); // 3 € + 1.5 € = 4.5 €

    Kleintransporter transporter = new Kleintransporter();
    transporter.addFahrt(new Fahrt(10, 90)); // 10 km * 0.30 = 3 € + 30 min * 0.25 = 7.5 € → 10.5 €

    // Elektrofahrzeuge
    Elektroroller eRoller = new Elektroroller();
    eRoller.addFahrt(new Fahrt(10, 0)); // 3 + 1.5 = 4.5 €

    EBike eBike = new EBike();
    eBike.addFahrt(new Fahrt(0, 15)); // 15 min * 0.125 = 1.875 €

    ETransporter eTransporter = new ETransporter();
    eTransporter.addFahrt(new Fahrt(5, 80)); // 5 * 0.30 + 20 * 0.25 = 1.5 + 5.0 = 6.5 €

    List<Fahrzeug> fahrzeuge = List.of(fahrrad, roller, transporter, eRoller, eBike, eTransporter);

    Umsatzberechner u = new Umsatzberechner();
    System.out.println("Gesamtumsatz: " + u.berechneGesamtumsatz(fahrzeuge) + " €");
    System.out.println("Elektro-Umsatz: " + u.berechneElektroumsatz(fahrzeuge) + " €");

    // Elektrofahrzeuge zur Ladestation zurücksenden
    for (Fahrzeug f : fahrzeuge) {
        if (f instanceof Elektrofahrzeug) {
            ((Elektrofahrzeug) f).kehreZurueckZurLadestation();
        }
    }
}
}
