package Klausuraufgaben.Fahrzeuge;

public class Kleintransporter  extends Fahrzeug{
    @Override
    public double berechneEntgelt(Fahrt f){
        if(f.min <= 60){
            return f.km * 0.30;
        }else{
            int zusatzMinuten = f.min -60;
            return (f.km * 0.30) + (zusatzMinuten * 0.25);
        }
    }
}
