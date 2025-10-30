package GBT_Fragen.Streams;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class IBAN {
    public static void main(String[] args) {
        int ungueltig = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("ibanliste.txt"))) {
            String zeile;
            while ((zeile = br.readLine()) != null) {
                if (zeile.startsWith("DE") && zeile.length() == 22) {
                    System.out.println(zeile);  // gültig
                } else {
                    ungueltig++;
                }
            }
        } catch (IOException e) {
            System.out.println("Fehler beim Lesen: " + e.getMessage());
        }

        System.out.println("Es wurden " + ungueltig + " ungültige IBANs gefunden.");
    }
}
