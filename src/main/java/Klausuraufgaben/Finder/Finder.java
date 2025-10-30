package Klausuraufgaben.Finder;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Finder {
    public BufferedReader getSystemInAsBufferedReader(){
        InputStreamReader isr = new InputStreamReader(System.in);
        return new BufferedReader(isr);
    }

    public void findStringInfiles(String searchString, String[] filenames){
        for(String filename : filenames){
            try(BufferedReader br = new BufferedReader(new FileReader(filename))){
                String line;
                int lineNumber = 1;

                while((line = br.readLine()) != null){
                    if(line.contains(searchString)){
                        System.out.println(filename + ": " + lineNumber + ": " + line);
                    }
                    lineNumber++;
                }
            }catch(IOException e){
                System.out.println("Fehler beim Lesen der Datei: " + filename);
            }
        }
    }

    public static void main(String[] args){
        Finder finder = new Finder();
        BufferedReader br = finder.getSystemInAsBufferedReader();
        String searchString = null;

        try{
            searchString = br.readLine();
            finder.findStringInfiles(searchString,args);
            br.close();
        }catch(IOException e){
            System.out.println("Einlesen fehlgeschlagen.");
        }
    }
}
