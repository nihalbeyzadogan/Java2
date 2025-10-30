package GBT_Fragen.Rabattfahig;

public class Produkt implements Rabattfahig{
    private String bezeichnung;
    private double preis;

    public Produkt(String bezeichnung, double preis){
        this.bezeichnung=bezeichnung;
        this.preis=preis;
    }

    @Override
    public boolean hatRabatt(){
        return preis > 100.0;
    }

    @Override
    public String toString(){
        return "Produkt  " + bezeichnung + "  mit Preis " + preis;
    }
}
