package de.thws.u22.ü1;

public class Interface implements Runnable {

    private String msg;
    
    public Interface(String msg) {

        this.msg = msg;
    }

    @Override
    public void run() {
        while(true) {
            System.out.println(msg);
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(new Interface("ying")); //wenn ich "Runnable" benutzen, brauch ich eine interface object
        Thread t2 = new Thread(new Interface("yang"));

        t1.start();
        t2.start();
    }
}
