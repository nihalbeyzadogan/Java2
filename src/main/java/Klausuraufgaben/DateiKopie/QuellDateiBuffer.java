package Klausuraufgaben.DateiKopie;

import java.io.*;
import java.util.Scanner;

public class QuellDateiBuffer {
    public void dateiKopie(){
        Scanner scanner= new Scanner(System.in);
        System.out.println("Geben Sie den Quell-Dateinamen ein: ");
        String quelpfad = scanner.nextLine();

        System.out.println("Geben Sie den Ziel-Dateinamen ein: ");
        String zielpfad = scanner.nextLine();

        File quelle = new File(quelpfad);
        File ziel = new File(zielpfad);

        System.out.println("Dateigröße vor dem Kopieren: " + quelle.length() + " Bytes");

        try(BufferedInputStream bis = new BufferedInputStream(new FileInputStream(quelle));
            BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(ziel))){
            byte[] buffer= new byte[4096];
            int gelesen;
            while((gelesen = bis.read(buffer)) != -1){
                bos.write(buffer, 0, gelesen);
            }
            System.out.println("Datei wurde erfolgreich kopiert.");
        }catch (IOException e){
            e.getMessage();
        }
        System.out.println("Dateigröße nach dem Kopieren: "+ ziel.length() + " bytes");
    }

    public static void main(String[] args){
        new QuellDateiBuffer().dateiKopie();
    }
}
