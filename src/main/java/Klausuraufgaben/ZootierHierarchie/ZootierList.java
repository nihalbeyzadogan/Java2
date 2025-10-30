package Klausuraufgaben.ZootierHierarchie;

import java.util.ArrayList;
import java.util.List;

public class ZootierList {
    List<Zootier> list = new ArrayList<>();

    public ZootierList(){
        list.add(new Elefant());
        list.add(new Löwe());
        list.add(new Papagei());
    }
    public void allTier(){
        for(Zootier z : list){
            z.makeSound();
        }
    }

    public static void main(String[] args) {
        ZootierList zoo = new ZootierList();
        zoo.allTier();
    }
}
