package Klausuraufgaben.Befehl;

public class Main {
    public static void main(String[] args){
        Befehl[] befehle = Befehl.values();

        for(Befehl b : befehle){
            b.ausführen();
        }
    }
}
