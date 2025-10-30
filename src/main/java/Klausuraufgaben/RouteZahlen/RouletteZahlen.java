package Klausuraufgaben.RouteZahlen;

import java.util.Iterator;

public class RouletteZahlen implements Iterable<Integer>{
    @Override
    public Iterator<Integer> iterator() {
        return new RouteZahlenIterator();
    }

        public static void main(String[] args) {
            RouletteZahlen rz = new RouletteZahlen();

            for (int zahl : rz) {
                System.out.println(zahl);
            }
        }
    }


