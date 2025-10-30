package de.thws.u22.ü1;

public class Lokal {

    public static void main(String[] args) {
    
        class LocalClass extends Thread {
            String msg;
        
            public LocalClass(String msg) {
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
        }
        
        LocalClass yang = new LocalClass("Yang");
        LocalClass ying = new LocalClass("Ying");

        yang.start();
        ying.start();
    }
}
