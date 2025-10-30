package Klausuraufgaben.Twotter;

import java.io.Serializable;

public class Message implements Serializable {
    private final String message;
    public Message(String message) {
        this.message = message;
    }
}
