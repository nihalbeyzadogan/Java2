package Klausuraufgaben.Konfigurator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Konfigurator {
    public static List<String> liesKongurationsdatei() throws IOException {
        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("src/konfig.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line.trim());
            }
        }

        return lines;
    }

    public static Map<String, String> parseKonfigToMap() throws IOException{
        List <String> lines = liesKongurationsdatei();
        Map <String,String> map = new HashMap<>();

        for(String line : lines){
            int index = line.indexOf('=');
            if(index != -1){
                String key = line.substring(0,index).trim();
                String value = line.substring(index + 1).trim();
                map.put(key, value);
            }
        }
        return map;
    }
}