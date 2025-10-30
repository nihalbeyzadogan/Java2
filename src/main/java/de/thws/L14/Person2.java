package de.thws.L14;

public class Person2 {
    private String vorname;
    private String nachname;
    private Adresse2 adresse;

    public Person2(String vorname, String nachname, Adresse2 adresse) {
        if(!Character.isUpperCase(vorname.charAt(0))){
            throw new RuntimeException("Vorname must start with an upper case letter");
        }
        this.vorname = vorname;
        this.nachname = nachname;
        this.adresse = adresse;
    }


}
