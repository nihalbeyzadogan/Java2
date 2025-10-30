package GBT_Fragen.Lieferfahrzeuge;

public abstract class Lieferfahrzeug {
    protected String fahrerName;
    public abstract double berechneLieferkosten(int km, double gewicht);
    public void druckeInfo(){
        System.out.println(fahrerName + " liefert.");
    }
}
