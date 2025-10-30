package de.thws.L15;

public class Professor extends Person {
    String fach;
    public Professor(String fach) {

        this.fach = fach;
    }
    @Override
    public void gibTaetigkeitAus(){

        System.out.println("Der Professor besucht das Fach " + fach);
    }
}
