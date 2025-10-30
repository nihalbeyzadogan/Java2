package Klausuraufgaben.Fahrzeuge;

public class Fahrrad extends Fahrzeug {
    @Override
    public double berechneEntgelt(Fahrt f){
        return f.min * 0.125;
    }
}
