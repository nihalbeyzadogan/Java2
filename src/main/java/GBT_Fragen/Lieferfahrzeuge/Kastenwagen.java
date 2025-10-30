package GBT_Fragen.Lieferfahrzeuge;

public class Kastenwagen extends Lieferfahrzeug{
    private static final int PREIS = 15;

    public Kastenwagen(){
        super();
    }

    @Override
    public double berechneLieferkosten(int km, double gewicht){
        if(gewicht > 30){
            return PREIS + (km * 0.1) + 10;
        }else{
        return PREIS + (km * 0.1);
        }
    }


}
