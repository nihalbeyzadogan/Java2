package GBT_Fragen.Thread;

public class Aufgabe implements Runnable{
    private String name;

    public Aufgabe(String name){
        this.name=name;
    }

    @Override
    public void run(){
        for (int i = 0; i < 3; i++){
            System.out.println(name + " " + i);
        }
    }
}
