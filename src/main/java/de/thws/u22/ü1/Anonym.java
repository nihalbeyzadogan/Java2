package de.thws.u22.ü1;

public class Anonym {

    public static void main(String[] args) {

        //lambda?
        Thread yang = new Thread( new Runnable() {
            public void run() {
                while (true) {
                    System.out.println("Yang");
                    try{
                        Thread.sleep(500);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });

        Thread ying = new Thread(new Runnable() {
            public void run() {
                while (true) {
                    System.out.println("Ying");
                    try {
                        Thread.sleep(500);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });

        yang.start();
        ying.start();
    }
}
