package de.thws.L15;

public class Textfrage extends QuizFrage{

    public Textfrage(String frage){

        super(frage);
    }

    @Override
    public String formatieren(){

        return frage + "  \nAntwort:  ";
    }
}
