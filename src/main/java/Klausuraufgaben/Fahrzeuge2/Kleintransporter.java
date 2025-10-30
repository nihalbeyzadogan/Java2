package Klausuraufgaben.Fahrzeuge2;

public class Kleintransporter extends Fahrzeuge{
    @Override
    public double berechneEntgelt(Fahrt f){
        if(f.min <= 60){
            return f.km * 0.30;
        }else{
            int minu = f.min -60;
            return (f.km * 0.30) + (minu * 0.25);
            }

        }
    }

