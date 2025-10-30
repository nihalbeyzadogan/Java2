package Klausuraufgaben.Fahrzeuge2;

public class ETransporter extends Kleintransporter implements LadeStation {
    @Override
    public void kehreZurückZurLadestation(){
        System.out.println("Etrsnsporter zurück");
    }
}
