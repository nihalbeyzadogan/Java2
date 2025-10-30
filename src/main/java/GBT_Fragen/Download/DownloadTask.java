package GBT_Fragen.Download;

public class DownloadTask implements Runnable{
    private String name;

    public DownloadTask(String name){
        this.name=name;
    }

    @Override
    public void run(){
        try{
            System.out.println("Download von " + name + " gestartet.");
            Thread.sleep(1000);
            System.out.println("Download von " + name + " abgeschlossen.");
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
