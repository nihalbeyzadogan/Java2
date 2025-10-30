package Klausuraufgaben.Bibliothek;

import java.util.ArrayList;
import java.util.List;

public class Bibliothek {
    private List<Buch> buecher = new ArrayList<>();

    public void addBuecher(List<Buch> neueBuecher){
        buecher.addAll(neueBuecher);
        buecher.sort(new VergleicheBuchAutorDannTitel());
    }

    public List<Buch> getBuecher(){
        return new ArrayList<>(buecher);
    }

    public List<Buch> getBuecherVonAutor(String autor) {
        return buecher.stream()
                .filter(b -> b.getAutor().equalsIgnoreCase(autor))
                .toList();
    }

}
