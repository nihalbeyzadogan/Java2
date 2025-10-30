package Klausuraufgaben.IBAN;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IbanReader {

    public static List<String> liesIbanAusDatei(String dateiname){
        List<String> ungueltigeIbans = new ArrayList<>();

        try{
            List<String> zeilen = Files.readAllLines(Paths.get(dateiname));

            for(String zeile : zeilen){
                String iban = zeile.trim();
                try {
                    IbanValidator.checkIban(iban);
                }catch (FalscheIBANException e){
                    ungueltigeIbans.add(iban);
                }
            }
        }catch (IOException e){
            throw new RuntimeException("Fehler beim Lesen der Datei: " + e.getMessage());
        }

        return ungueltigeIbans;
    }

    public static Map<String, List<String>> liesIbanAusDateien(List<String> dateinamen){
        Map<String, List<String>> fehlerhafteIbansMap = new HashMap<>();

        for(String dateiname : dateinamen){
            List<String> fehlerhafte = liesIbanAusDatei(dateiname);

            if(!fehlerhafte.isEmpty()){
                fehlerhafteIbansMap.put(dateiname, fehlerhafte);
            }
        }
        return fehlerhafteIbansMap;
    }
}
