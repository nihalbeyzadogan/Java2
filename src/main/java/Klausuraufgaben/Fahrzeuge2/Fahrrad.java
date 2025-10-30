package Klausuraufgaben.Fahrzeuge2;

public class Fahrrad extends Fahrzeuge{
    @Override
    public double berechneEntgelt(Fahrt f) {
        return f.min * 0.125;
    }
}
