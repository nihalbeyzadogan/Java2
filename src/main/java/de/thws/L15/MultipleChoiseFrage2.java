package de.thws.L15;

public class MultipleChoiseFrage2 extends QuizFrage2 {

    private String[] antworten;

    public MultipleChoiseFrage2(String frage, String[] antworten) {
        super(frage);
        this.antworten=antworten;
    }

    public void printFrage() {
        System.out.println("Multiple Choise Frage");
        System.out.println(frage);
        System.out.println("Antwort");
        char buchstaben ='A';
        for(String antworten :antworten) {
            System.out.println(buchstaben+ ":" +antworten);
            buchstaben++;
        }
    }
}
