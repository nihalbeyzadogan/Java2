package Klausuraufgaben.Buchverwaltung;

public abstract class Buch {
    protected  String titel;
    protected  String autor;

    public Buch(String titel, String autor){
        this.titel=titel;
        this.autor=autor;
    }
    public abstract void zeigeInfo();

}
