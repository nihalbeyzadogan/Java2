package de.thws.L14;

public class Person {
    private String vorname;
    private String nachname;
    private Adresse adresse;

    public Person(String vorname, String nachname, Adresse adresse) {
        if(!Character.isUpperCase(vorname.charAt(0))){
            throw new IllegalArgumentException("Vorname must start with an upper case letter");
        }
        this.vorname = vorname;
        this.nachname = nachname;
        this.adresse = adresse;

    }
}
