package Klausuraufgaben.Fzeug;

public class Elektroauto extends Fahrzeug{
    @Override
    public double tanskstand() {
        return 80.0;
    }
    @Override
    public void fahre(){
        System.out.println("Elektroauto fahrt.");
    }

    @Override
    public void beschleunige(int a){
        System.out.println("");
    }
}
