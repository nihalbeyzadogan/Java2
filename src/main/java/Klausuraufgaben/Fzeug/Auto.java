package Klausuraufgaben.Fzeug;

public class Auto extends Fahrzeug{

    public Auto(){
        this.gw=200;
    }
    @Override
    public double tanskstand() {
        return 60.0;
    }
    @Override
    public void fahre(){
        System.out.println("Auto fahrt.");
    }

    @Override
    public void beschleunige(int a){
        if(this.gw < a){
            System.out.println("Schnell");
        }
    }
}
