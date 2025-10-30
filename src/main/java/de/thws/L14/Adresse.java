package de.thws.L14;

public class Adresse {
    private String strasse;
    private String hausnummer;
    private String plz;
    private String ort;

    public Adresse(String strasse, String hausnummer, String plz, String ort) {
        if (!Character.isUpperCase(strasse.charAt(0))) {
            throw new IllegalArgumentException("strasse must start with an upper case letter");
        }
        if (!Character.isUpperCase(ort.charAt(0))) {
            throw new IllegalArgumentException("ort must start with an upper case letter");
        }
        if (!Character.isDigit(hausnummer.charAt(0))) {
            throw new IllegalArgumentException("hausnummer must start with a number");
        }
        this.strasse=strasse;
        this.hausnummer=hausnummer;
        this.plz=plz;
        this.ort=ort;
    }
}
