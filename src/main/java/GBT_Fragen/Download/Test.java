package GBT_Fragen.Download;

public class Test {
    public static void main (String[] args){
        Thread t1 = new Thread(new DownloadTask("file1.zip"));
        Thread t2 = new Thread(new DownloadTask("file2.pdf"));
        Thread t3 = new Thread(new DownloadTask("file3.mp4"));

        t1.start();
        t2.start();
        t3.start();
    }
}
