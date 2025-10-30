package de.thws.L15;

public class Quiz {
    QuizFrage[] fragen;

    public void printQuizBogen() {
        for (int i = 0; i < fragen.length; i++) {
            fragen[i].formatieren();
        }
    }
}
