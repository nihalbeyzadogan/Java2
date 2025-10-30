package GBT_Fragen.Lambda;

import java.util.ArrayList;
import java.util.List;

public class Util {
    public static <T> List<T> filter(List<T> eingabe, Check<T> tester){
        List<T> gefiltert = new ArrayList<>();

        for(T elem : eingabe){
            if (tester.test(elem)){
                gefiltert.add(elem);
            }
        }
        return gefiltert;
    }

    public static void main(String[] args) {
        List<String> namen = List.of("Taha", "Beyza", "Zeynep", "ALi");

        List<String> ergebnis = Util.filter(namen, s -> s.contains("e"));

        System.out.println("Gefiltert:");
        ergebnis.forEach(System.out::println);
    }
}
