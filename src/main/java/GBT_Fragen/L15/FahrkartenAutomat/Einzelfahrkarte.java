package GBT_Fragen.L15.FahrkartenAutomat;

public class Einzelfahrkarte extends Fahrkarte{
    private static final double einzahlfahrkarte = 2.80;

    public Einzelfahrkarte(String name){
        super(name);
    }

    @Override
    public double berechnePreis(){
        return einzahlfahrkarte;
    }
}
