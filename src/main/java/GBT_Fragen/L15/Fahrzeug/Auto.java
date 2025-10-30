package GBT_Fragen.L15.Fahrzeug;

public class Auto extends Fahrzeug{

    public Auto(String marke){
        super(marke);
    }

    @Override
    public String beschreibe(){
        return "Ein Auto von Marke " + marke;
    }
}
