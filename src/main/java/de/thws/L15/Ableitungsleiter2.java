package de.thws.L15;

public class Ableitungsleiter2 extends Angesteller2{

    public Ableitungsleiter2(String vorname, String nachname, String id, double grundgehalt, int datum) {
        super(vorname, nachname, id, grundgehalt, datum);
        this.setGehaltsfaktor(2.0);

    }

    public void befoerdern(Angestellter a){
        double aktuellerFaktor = a.getGehaltsfaktor();
        a.setGehaltsfaktor(aktuellerFaktor + 1.1);
    }

}
