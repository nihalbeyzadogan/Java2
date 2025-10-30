package de.thws.L18.u1;

import java.io.*;

public class Studiengangssplitter {
    static void splitStudiengaenge(String path) throws IOException, MatrikelNummerException {
        try (BufferedReader br = new BufferedReader(new FileReader(path));
             BufferedWriter inf = new BufferedWriter(new FileWriter("InfNr.txt"));
             BufferedWriter ec = new BufferedWriter(new FileWriter("ECNr.txt") );
             BufferedWriter winf = new BufferedWriter(new FileWriter("WinfNr.txt"))) {

            do {
                String line = br.readLine();
                if (line == null || line.isEmpty())
                    break;

                try {
                    int matrikelNummer = Integer.parseInt(line);

                    if (matrikelNummer >= 5000000 && matrikelNummer <= 5099999) {
                        winf.write(line);
                        winf.newLine();
                    } else if (matrikelNummer >= 5100000 && matrikelNummer <= 5199999) {
                        inf.write(line);
                        inf.newLine();
                    } else if (matrikelNummer >= 6100000 && matrikelNummer <= 6199999) {
                        ec.write(line);
                        ec.newLine();
                    } else {
                        throw new MatrikelNummerException("Ungültige Matrikelnummer: " + line);
                    }

                } catch (NumberFormatException e) {
                    System.err.println("NumberFormatException: " + e.getMessage());
                }
            } while (true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        try {
            splitStudiengaenge("/Users/BEYZA/Desktop/Intellij/up_2/src/main/java/de/thws/L18/u1/nummer.txt");
        } catch (MatrikelNummerException e) {
            System.err.println("Matrikelnummer-Fehler: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("IO-Fehler: " + e.getMessage());
        }
    }
}
