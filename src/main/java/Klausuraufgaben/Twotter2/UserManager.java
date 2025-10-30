package Klausuraufgaben.Twotter2;

import java.io.*;
import java.util.List;

public class UserManager implements ObjectManager<User> {
    private static final String DATEINAME = "user.dat";

    @Override
    public void serialize(List<User> users) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATEINAME))) {
            out.writeObject(users);
        } catch (IOException e) {
            throw new RuntimeException("Fehler beim Schreiben: " + e.getMessage());
        }
    }

    @Override
    public List<User> deserialize() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(DATEINAME))) {
            return (List<User>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Fehler beim Lesen: " + e.getMessage());
        }
    }
}
