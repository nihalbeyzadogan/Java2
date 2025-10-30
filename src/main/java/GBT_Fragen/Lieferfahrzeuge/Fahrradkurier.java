package GBT_Fragen.Lieferfahrzeuge;

public class Fahrradkurier extends Lieferfahrzeug{
    String fahrername;

    public Fahrradkurier(String fahrername){
        super();
        this.fahrername=fahrername;
    }
    @Override
    public double berechneLieferkosten(int km, double gewicht){
        if(gewicht >10){
            return -1;
        }else{
            return (km * 0.2);
        }
    }

    @Override
    public void druckeInfo(){
        System.out.println("Fahrradkurier " + fahrername + " ist unterwegs." );
    }

}
