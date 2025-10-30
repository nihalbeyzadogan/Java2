package GBT_Fragen.Fahrzeug;

public class Fahrrad extends Fahrzeug {

    public Fahrrad(){
        super();
    }

    @Override
    public double berechneKosten(int km){
        return (km * 0.1);
    }
}
