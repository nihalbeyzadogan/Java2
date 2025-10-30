package Klausuraufgaben.Gerate;

public class Lampe implements Bedienbar {
    @Override
    public void einscahlten(){
        System.out.println("OPEN");
    }
    @Override
    public void ausscahlten(){
        System.out.println("CLOSE");
    }

}
