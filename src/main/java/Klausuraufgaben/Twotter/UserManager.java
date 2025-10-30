package Klausuraufgaben.Twotter;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserManager implements ObjectManager<User> {
    private final String file = "user.txt";

    @Override
    public void serialize(List<User> object){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(object);
        }catch (IOException e){
            throw new RuntimeException("Fehler beim Speichern." ,e);
        }
    }

    @Override
    public List<User> deserialize(){
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<User>) ois.readObject();
        }catch (IOException | ClassNotFoundException e){
            throw new RuntimeException("Fehler beim Laden." ,e);
        }
    }
        public static void main(String[] args) {
            List<User> users = new ArrayList<>();
            users.add(new User("alice", "1234"));
            users.add(new User("bob", "5678"));

            UserManager manager = new UserManager();
            manager.serialize(users);

            List<User> geladen = manager.deserialize();
            for (User u : geladen) {
                System.out.println("Benutzer: " + u.getBenutzername());
            }
        }
    }


