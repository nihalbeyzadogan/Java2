package Klausuraufgaben.DateiKopie;

import java.io.*;

public class Quelldatei {
    public void dateiKopie(){
        try(InputStream is = new FileInputStream("quelle.dat");
            OutputStream os = new FileOutputStream("ziel.dat")){
            int b;
            while((b = is.read()) != -1){
                os.write(b);
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
