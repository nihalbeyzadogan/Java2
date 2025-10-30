package Klausuraufgaben.Fzeug;

public class Fahrrad extends Fahrzeug{

    public Fahrrad(){
        this.gw=40;
    }

    @Override
    public double tanskstand() {
        return 0.0;
    }
    @Override
    public void fahre(){
        System.out.println("Fahrrad fahrt.");
    }
    @Override
    public void beschleunige(int a){
        if(this.gw < a){
            System.out.println("SCHNELL");
        }
    }
}
