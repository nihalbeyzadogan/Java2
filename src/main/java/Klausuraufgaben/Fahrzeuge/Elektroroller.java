package Klausuraufgaben.Fahrzeuge;

public class Elektroroller extends Motorroller implements Elektrofahrzeug{
    @Override
    public void kehreZurueckZurLadestation(){
        System.out.println("Elektroroller wird geladen...");
    }
}
