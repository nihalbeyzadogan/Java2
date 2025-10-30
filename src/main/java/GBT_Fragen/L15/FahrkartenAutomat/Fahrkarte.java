package GBT_Fragen.L15.FahrkartenAutomat;

public abstract class Fahrkarte {
    protected String fahrziel;

    public Fahrkarte(String fahrziel){
        this.fahrziel=fahrziel;
    }

    public abstract double berechnePreis();
}
