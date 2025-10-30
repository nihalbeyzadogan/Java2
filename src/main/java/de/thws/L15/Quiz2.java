package de.thws.L15;

import java.util.ArrayList;

public class Quiz2 {
    private ArrayList<QuizFrage2> fragen;

    public Quiz2() {
        fragen = new ArrayList<>();
    }

    public void addFrage(QuizFrage2 frage) {
        fragen.add(frage);
    }

    public void printFragen(){
        for(QuizFrage2 frage: fragen){
            frage.printFrage();
            System.out.println();
        }
    }
}
