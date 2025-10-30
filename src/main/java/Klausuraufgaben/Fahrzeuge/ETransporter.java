package Klausuraufgaben.Fahrzeuge;

public class ETransporter extends Kleintransporter implements Elektrofahrzeug{
    @Override
    public void kehreZurueckZurLadestation(){
        System.out.println("ETransporter wird geladen...");
    }
}
