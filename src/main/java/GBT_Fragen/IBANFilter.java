package GBT_Fragen;

import java.io.*;

public class IBANFilter {
    public static void main(String[] args) {
        try (
                BufferedReader reader = new BufferedReader(new FileReader("src/GBT_Fragen/resources/ibanliste.txt"));
                BufferedWriter writer = new BufferedWriter(new FileWriter("korrekte.txt"))
        ) {
            String zeile;
            while ((zeile = reader.readLine()) != null) {
                if (zeile.startsWith("DE") && zeile.length() == 22) {
                    System.out.println("Korrekte IBAN: " + zeile);
                    writer.write(zeile);
                    writer.newLine();
                } else {
                    System.out.println("Ungültige IBAN: " + zeile);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
