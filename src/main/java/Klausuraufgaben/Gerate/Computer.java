package Klausuraufgaben.Gerate;

public class Computer implements Bedienbar{
    public int count;


    @Override
    public void einscahlten(){
        System.out.println("OPEN");
        count++;
        System.out.println(count);
    }

    @Override
    public void ausscahlten(){
        System.out.println("CLOSE");
    }

}
