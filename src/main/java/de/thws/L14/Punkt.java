package de.thws.L14;

public class Punkt {
    int x;
    int y;
    public  void versciebePunkt(int zielX, int zielY) {
        if(zielX < 0 || zielY < 0 || zielX > 1920 || zielY > 1080) {

            throw new IllegalArgumentException("Punkt ziel ist nicht gefunden!");
        } else {
            x = zielX;
            y = zielY;
        }
        }
}
