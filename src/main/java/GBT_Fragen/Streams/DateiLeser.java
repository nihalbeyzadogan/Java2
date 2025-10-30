package GBT_Fragen.Streams;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DateiLeser{
public static void main(String[] args) {
    try(BufferedReader br = new BufferedReader(new FileReader("daten.txt"))){
        String zeile;
        while((zeile = br.readLine()) != null){
            System.out.println(zeile);
        }
    }catch (IOException e){
        System.out.println("Fehler beim Lesen: " + e.getMessage());
    }
}
}
