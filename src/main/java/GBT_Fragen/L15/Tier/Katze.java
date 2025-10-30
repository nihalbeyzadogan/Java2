package GBT_Fragen.L15.Tier;

public class Katze extends Tier{
    private String name;

    public Katze(String name){
        super(name);
    }

    @Override
    public String gibLaut(){
        return "Miau";
    }
}
