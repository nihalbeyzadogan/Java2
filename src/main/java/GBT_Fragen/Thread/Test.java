package GBT_Fragen.Thread;

public class Test {
    public static void main(String[] args){
        Thread t1 = new Thread(new Aufgabe("Thread A"));
        Thread t2 = new Thread(new Aufgabe("Thread B"));

        t1.start();
        t2.start();
    }
}
