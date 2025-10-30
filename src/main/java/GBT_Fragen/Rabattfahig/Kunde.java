package GBT_Fragen.Rabattfahig;

public class Kunde implements Rabattfahig{
    private String name;
    private boolean istPremium;

    public Kunde(String name, boolean istPremium){
        this.name=name;
        this.istPremium=istPremium;
    }

    @Override
    public boolean hatRabatt(){
        return istPremium;
    }

    @Override
    public String toString(){
        return "Premium-Kunde: " + name;
    }
}
