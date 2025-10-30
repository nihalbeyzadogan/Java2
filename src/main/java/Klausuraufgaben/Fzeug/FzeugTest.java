package Klausuraufgaben.Fzeug;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FzeugTest {
    List<Fahrzeug> ls = new ArrayList<>();

    public FzeugTest(){

        ls.add(new Auto());
        ls.add(new Fahrrad());
        ls.add(new Elektroauto());

    }


    public void fahrzeugTesten(int a){
        for(Fahrzeug f : ls){
            f.fahre();
            System.out.println(f.tanskstand());
            f.beschleunige(a);
        }
    }

    public static void main(String[] args){
        FzeugTest f = new FzeugTest();
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        f.fahrzeugTesten(a);

    }
}
