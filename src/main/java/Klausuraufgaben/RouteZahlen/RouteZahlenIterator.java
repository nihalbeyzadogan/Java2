package Klausuraufgaben.RouteZahlen;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Random;

public class RouteZahlenIterator implements Iterator<Integer> {
    private Random random = new Random();
    private int zeroCount = 0;
    private boolean finished = false;

    @Override
    public boolean hasNext(){
        return !finished;
    }

    @Override
    public Integer next(){
        if(!hasNext()){
            throw new NoSuchElementException("Kein  weiteres Element");
        }

        int zahl = random.nextInt(37);
        int random = (int) (Math.random() * 36) +1;

        if(zahl == 0){
            zeroCount++;
            if(zeroCount == 3){
                finished = true;
            }
        }
        return zahl;
    }

    @Override
    public void remove(){
        throw new UnsupportedOperationException("remove() wird nicht unterstüzt");
    }

    public static void main(String[] args) {
        RouteZahlenIterator it = new RouteZahlenIterator();

            while (it.hasNext()) {
                int zahl = it.next();
                System.out.println(zahl);
            }
        }
    }

//String t = "alksjdla";
//StringFormatter a = new StringFormatter(t);
//String reys= a.
//Stream a = liste.stream();
//a.
//        .
