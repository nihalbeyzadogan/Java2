package GBT_Fragen.L15.Tier;

public abstract class Tier {
    private String name;

    public Tier(String name){
        this.name=name;
    }

    public abstract String gibLaut();
}
