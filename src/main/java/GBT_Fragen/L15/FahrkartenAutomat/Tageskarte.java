package GBT_Fragen.L15.FahrkartenAutomat;

public class Tageskarte extends Fahrkarte{
    private static final double tageskarte = 5.00;

    public Tageskarte(String name){
        super(name);
    }

    @Override
    public double berechnePreis(){
        return tageskarte;
    }
}
