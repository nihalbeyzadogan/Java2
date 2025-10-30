package de.thws.u22.ü2;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
//Modifizieren Sie die Klasse PrimzahlThread dahingehend, dass der PrimzahlThread
//im Konstruktor eine Liste der zu überprüfenden Zahlen entgegennimmt.

public class PrimzahlThread implements Runnable {
    List<Integer> list;
    HashMap<Integer, Boolean> ergebnis;

    public PrimzahlThread(List<Integer> list) {
        this.list = list;
    }

    public boolean isPrimzahl(int zahl) {
        if (zahl < 2)
            return false;

        for (int i = 2; i <= Math.sqrt(zahl); i++) {
            if (zahl % i == 0)
                return false;
        }
        return true;
    }

    //In der run-Methode soll der PrimzahlThread nun alle Zahlen der Liste daraufhin
    //überprüfen, ob diese prim sind.
    public void run() {
        ergebnis = new HashMap<>();

        for (int zahl : list) {
            ergebnis.put(zahl, isPrimzahl(zahl));
        }
    }
    //In der main-Methode sollen mehrere PrimzahlThread-Objekte gestartet werden.
    //Dann soll der Haupt-Thread auf die Threads warten und die Ergebnisse der einzelnen
    //Threads in einer einzigen Map zusammenlegen.

    public static void main(String[] args) {
        List<Integer> ersteList = Arrays.asList(1, 2, 3, 4);
        List<Integer> zweiteList = Arrays.asList(5, 6, 7, 8);
        List<Integer> dritteList = Arrays.asList(9, 10, 341, 633910099);

        PrimzahlThread ersteP = new PrimzahlThread(ersteList);
        Thread erste = new Thread(ersteP);
        PrimzahlThread zweiteP = new PrimzahlThread(zweiteList);
        Thread zweite = new Thread(zweiteP);
        PrimzahlThread dritteP = new PrimzahlThread(dritteList);
        Thread dritte = new Thread(dritteP);

        erste.start();
        zweite.start();
        dritte.start();

        try {
            erste.join(); //wartet
            zweite.join();
            dritte.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        //Die Mappings sollen wie in Aufgabe b) dargestellt ausgegeben werden.

        HashMap<Integer, Boolean> gesamte = new HashMap<>();

        gesamte.putAll(ersteP.ergebnis);
        gesamte.putAll(zweiteP.ergebnis);
        gesamte.putAll(dritteP.ergebnis);


        for (Map.Entry<Integer, Boolean> entry : gesamte.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
