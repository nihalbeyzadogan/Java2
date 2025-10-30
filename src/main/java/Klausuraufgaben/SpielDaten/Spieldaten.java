package Klausuraufgaben.SpielDaten;

import java.io.Serializable;
import java.util.*;

public class Spieldaten implements Serializable {

    private final int geld;
    private final List<String> spielerIDs;

    private Spieldaten(int geld, List<String> spielerIDs){
        this.geld = geld;
        this.spielerIDs = Collections.unmodifiableList(new ArrayList<>(spielerIDs));
    }

    public int getGeld() {
        return geld;
    }

    public List<String> getSpielerIDs() {
        return spielerIDs;
    }

    public static class SpieldatenBuilder {
        private int geld;
        private List<String> spielerIDs = new ArrayList<>();

        public SpieldatenBuilder geld(int geld) {
            this.geld = geld;
            return this;
        }

        public SpieldatenBuilder add(String spielerID) {
            this.spielerIDs.add(spielerID);
            return this;
        }

        public Spieldaten build() {
            return new Spieldaten(geld, spielerIDs);
        }
    }

    public static void main(String[] args) {
        Spieldaten daten = new Spieldaten.SpieldatenBuilder()
                .geld(1000)
                .add("abc")
                .add("xyz")
                .build();

        System.out.println("Geld: " + daten.getGeld());
        System.out.println("SpielerIDs: " + daten.getSpielerIDs());

    }
}
