package de.thws.L14;

public class Kugelvolumen {
    public static double berechneKugelvolumen(double radius){
        if (radius < 0) {
            throw new IllegalArgumentException("Radius darf nicht negativ sein.");
        }
        return 4/3 + Math.PI * radius * radius * radius;
    }

    public static void main(String[] args) {
        System.out.println(berechneKugelvolumen(0));
        System.out.println(berechneKugelvolumen(1));
        System.out.println(berechneKugelvolumen(5));

    }
}
