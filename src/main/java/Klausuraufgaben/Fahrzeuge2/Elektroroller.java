package Klausuraufgaben.Fahrzeuge2;

public class Elektroroller extends Motorroller implements LadeStation{
    @Override
    public void kehreZurückZurLadestation(){
        System.out.println("Elektroroller zurück");
    }
}
