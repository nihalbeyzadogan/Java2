package Klausuraufgaben.Fahrzeuge2;

public class Motorroller extends Fahrzeuge{
    @Override
    public double berechneEntgelt(Fahrt f){
        return 3 + (0.15 * f.km);
    }
}
