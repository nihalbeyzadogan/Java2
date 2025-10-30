package Klausuraufgaben.Buchverwaltung;

public class Lernbuch extends Buch{
    private String fachgebiet;
    public Lernbuch(String title, String autor, String fach){
        super(title,autor);
        this.fachgebiet=fach;
    }

    @Override
    public void zeigeInfo(){
        System.out.println(" Fach: " + fachgebiet );
    }
}
