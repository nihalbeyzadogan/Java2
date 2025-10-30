package GBT_Fragen.L15.Tier;

public class Hund extends Tier{
    private String name;

    public Hund(String name){
        super(name);
    }

    @Override
    public String gibLaut(){
        return "Wuff";
    }
}
