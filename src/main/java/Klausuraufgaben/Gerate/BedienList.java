package Klausuraufgaben.Gerate;

import java.util.ArrayList;
import java.util.List;

public class BedienList {
    List<Bedienbar> bd = new ArrayList<>();

    public BedienList(){
        bd.add(new Computer());
        bd.add(new Lampe());
    }

    public void zeigeInfo(){
        for(Bedienbar b : bd){
            b.einscahlten();
            b.ausscahlten();
        }
    }
    public static void main(String[] args){
        BedienList bl = new BedienList();
         bl.zeigeInfo();


    }
}
