package GBT_Fragen.USer;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class UserLesen {
    public static void main(String[] args){
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("user.ser"))){
           // User geladenerUser = (User) ois.readObject();
           // System.out.println("Geladener Benutzer: " + geladenerUser);
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
