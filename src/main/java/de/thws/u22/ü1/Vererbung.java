package de.thws.u22.ü1;
//Schreiben Sie ein Programm, welches einen zusätzlichen Thread startet. Der
//zusätzliche Thread soll alle 0,5 Sekunden „Yang“ ausgeben. Der Ausgangs-Thread soll
//alle 0,5 Sekunden „Yin“ ausgeben

public class Vererbung extends Thread { // runnable auch ok.

    private String msg;
    
    public Vererbung(String msg) {
        this.msg = msg;
    }
    
    public void run() {
        while (true) {
            System.out.println(msg);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    //Programmieren Sie Ihren zusätzlichen Thread so, dass er im Konstruktor die
    //Nachricht entgegennimmt, die er ausgeben soll! Starten Sie in der main-Methode
    //zwei Instanzen Ihres Threads. Der eine soll alle 0,5 Sekunden „Yin“ ausgeben, der
    //andere „Yang“.

    public static void main(String[] args) {
        Vererbung yangThread = new Vererbung("Yang");
        Vererbung yingThread = new Vererbung("Ying");

        yingThread.start();
        yangThread.start();
    }
}
