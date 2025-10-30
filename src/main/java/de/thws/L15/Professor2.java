package de.thws.L15;

public class Professor2 extends Person2{
    String fach;

    public Professor2(String fach) {
        this.fach = fach;
    }

    @Override
    public void gibTaetigkeitAus(){
        System.out.println("Der Student besucht das Fach " + fach);
    }
}
