package GBT_Fragen.Fahrzeug;


public class Transporter extends Fahrzeug {
    private static final int PREIS = 20;


    public Transporter(){
        super();

    }

    @Override
    public double berechneKosten(int km){
        return PREIS + (km * 0.5);
    }
}
