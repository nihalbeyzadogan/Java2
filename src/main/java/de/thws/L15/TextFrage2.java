package de.thws.L15;

public class TextFrage2 extends QuizFrage2{
    public TextFrage2(String frage) {
        super(frage);
    }

    public void printFrage() {
        System.out.println(frage);
        System.out.println("\nAntwort:\n");
    }
}
