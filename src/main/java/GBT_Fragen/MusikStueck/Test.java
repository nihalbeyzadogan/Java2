package GBT_Fragen.MusikStueck;

import java.util.Collections;

public class Test {
    public static void main(String[] args) {
        Musiksammlung ms = new Musiksammlung();

        ms.hinzufuegen(new MusikStueck("Shape of You", "Ed Sheeran", 240));
        ms.hinzufuegen(new MusikStueck("Blinding Lights", "The Weeknd", 200));
        ms.hinzufuegen(new MusikStueck("Perfect", "Ed Sheeran", 250));

        System.out.println("Alle:");
        ms.gibAlle().forEach(System.out::println);

        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");

        System.out.println("\nSüreye göre sıralı:");
        Collections.sort(ms.gibAlle());
        ms.gibAlle().forEach(System.out::println);
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");

        System.out.println("\nSüreye göre ters sıralı:");
        Collections.sort(ms.gibAlle(), new VergleicheMusikStueckLaengeAbsteigend());
        ms.gibAlle().forEach(System.out::println);

        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");

        System.out.println("\nBaşlığa göre sıralı:");
        Collections.sort(ms.gibAlle(), new VergleicheMusikStueckTitel());
        ms.gibAlle().forEach(System.out::println);

        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");

        System.out.println("\nFinde Titel:");
        System.out.println(ms.findeTitel("Perfect"));

        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");

        System.out.println("\nEntferne nach Interpret (Ed Sheeran):");
        ms.entferneNachInterpret("Ed Sheeran");
        ms.gibAlle().forEach(System.out::println);

    }
}
