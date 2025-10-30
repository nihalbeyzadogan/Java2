package GBT_Fragen.USer;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class UserSpeichern {
    public static void main(String[] args){
        User u = new User("Beyza", 22);

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("user.ser"))){
            oos.writeObject(u);
            System.out.println("Benutzer wurde gespeichert.");
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
