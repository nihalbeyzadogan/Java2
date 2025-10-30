package Klausuraufgaben.Fahrzeuge2;

import java.util.List;

public class Umsatzberechner {
    public static double umsatzBerechner(List<Fahrzeuge> f){
        double sum = 0.0;
        for(Fahrzeuge fa : f){
            for(Fahrt fahrt : fa.farten){
                sum += fa.berechneEntgelt(fahrt);
            }
        }
        return sum;
    }

    public double umsatzEBerechner(List<Fahrzeuge> f){
        double sum = 0.0;
        for(Fahrzeuge fa : f){
            if(f instanceof LadeStation)
            for(Fahrt fahrt : fa.farten){
                sum += fa.berechneEntgelt(fahrt);
            }
        }
        return sum;
    }
}
