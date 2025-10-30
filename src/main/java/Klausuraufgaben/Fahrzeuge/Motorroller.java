package Klausuraufgaben.Fahrzeuge;

public class Motorroller extends Fahrzeug {
    @Override
    public double berechneEntgelt(Fahrt f){
        return 3.0 + f.km * 0.15;
    }
}
