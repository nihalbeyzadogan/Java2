package GBT_Fragen.Streams;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class DateiSchreiber {
    public static void main(String[] args){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("datei.txt"))){
            bw.write("Hallo");
            bw.newLine();
            bw.write("asdas");
        }catch(IOException e){
            System.out.println("Fehler beim Schreiben: " + e.getMessage());
        }
    }
}
