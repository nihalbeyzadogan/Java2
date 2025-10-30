package de.thws.L17;

import java.io.FileOutputStream;
import java.io.IOException;

public class DoublerMain {
    public static void main(String[] args) {
        FileOutputStream fos1 = null;
        FileOutputStream fos2 = null;
        OutputStreamDoubler doubler = null;

        try {
            fos1 = new FileOutputStream("file1.txt", false);
            fos2 = new FileOutputStream("file2.txt", false);
            doubler = new OutputStreamDoubler(fos1, fos2);

            doubler.write(65); // 'A'
            doubler.write(66); // 'B'
            doubler.write(67); // 'C'

        } catch (IOException e) {
            System.err.println("Fehler beim Schreiben");
        } finally {
            try {
                if (doubler != null) {
                    doubler.close();
                }
            } catch (IOException e) {
                System.err.println("Fehler beim Schließen des Doublers");
            }
        }
    }
}
