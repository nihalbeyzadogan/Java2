package Klausuraufgaben.Fahrzeuge;

public class EBike extends Fahrrad implements Elektrofahrzeug{
    @Override
    public void kehreZurueckZurLadestation(){
        System.out.println("Ebike wird geladen...");
    }
}
