package de.thws.L15;

public class Multiplechoisefrage extends QuizFrage{
    private String[] antworten;

    public Multiplechoisefrage(String frage,String[] antworten) {
        super(frage);
        this.antworten = antworten;
    }

    public String formatieren(){
        String output = "Fragentext:\n" + frage + "\n\nAntwortmöglichkeiten:\n";
        for (int i = 0; i < antworten.length; i++) {
            output += Character.toString('A' + i) + ": " + antworten[i] + "\n";
        }

        return output;
    }
}
