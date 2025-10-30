package Klausuraufgaben.Morse;

import java.util.HashMap;
import java.util.Map;

public class Morse {
    public static String charToMorseCode(char c) {
        String morseCode = switch (c) {
            case 'A' -> ".-";
            case 'B' -> "−...";
            case 'C' -> "−.-.";
            case 'D' -> "-..";
            case 'E' -> ".";
            case 'F' -> "..-.";
            case 'G' -> "--.";
            case 'H' -> "....";
            case 'I' -> "..";
            case 'J' -> ".---";
            case 'K' -> "_._";
            case 'L' -> ".-..";
            case 'M' -> "--";
            case 'N' -> "-.";
            case 'O' -> "---";
            case 'P' -> ".--.";
            case 'Q' -> "--.-";
            case 'R' -> ".-.";
            case 'S' -> "...";
            case 'T' -> "-";
            case 'U' -> "..-";
            case 'V' -> "...-";
            case 'W' -> ".--";
            case 'X' -> "-.. -";
            case 'Y' -> "-.--";
            case 'Z' -> "--..";
            default ->
                    throw new RuntimeException("Unexpected value: "+c);
        };
        return morseCode;
    }

    public Map<String,String> getMorseCodeMap(){
        Map <String,String> map =new HashMap<>();
        for(char c = 'A' ; c <= 'Z'; c++){
            map.put(String.valueOf(c), charToMorseCode(c));
        }
        return map;
    }

    public String zeichenketteToMorse(String s){
        Map<String, String> morseMap = getMorseCodeMap();
        StringBuilder sb = new StringBuilder();

        for(char c : s.toUpperCase().toCharArray()){
            String key = String.valueOf(c);
            if(morseMap.containsKey(key)){
                sb.append(morseMap.get(key)).append(" ");
            }
        }
        return sb.toString().trim();
    }
}