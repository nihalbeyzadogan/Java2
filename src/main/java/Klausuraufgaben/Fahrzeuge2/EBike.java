package Klausuraufgaben.Fahrzeuge2;

public class EBike extends Fahrrad implements LadeStation{
    @Override
    public void kehreZurückZurLadestation(){
        System.out.println("Ebike zurück");
    }
}
