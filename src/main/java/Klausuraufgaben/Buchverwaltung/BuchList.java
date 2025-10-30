package Klausuraufgaben.Buchverwaltung;

import java.util.ArrayList;
import java.util.List;

public class BuchList {
    List<Buch> b;

    public BuchList(){
        b = new ArrayList<>();
        b.add(new Lernbuch("asdasd","aölsdkölasd", "Geo"));
        b.add(new Roman("asdasd","aölsdkölasd", "bidi"));
    }

    public void zeigeInfo(){
        for(Buch ba: b){
            ba.zeigeInfo();
        }
    }

    public static void main(String[] args){
        BuchList baa = new BuchList();
        baa.zeigeInfo();

    }
}
