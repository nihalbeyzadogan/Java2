package Klausuraufgaben.Twotter2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.*;

public class TwotterSystem {
    private Map<User, List<Message>> userMesgs = new HashMap<>();

    public void addMessage(User u, Message msg) {
        userMesgs.computeIfAbsent(u, k -> new ArrayList<>()).add(msg);
    }

    public List<Message> getAllMessages() {
        List<Message> result = new ArrayList<>();
        for (List<Message> messages : userMesgs.values()) {
            result.addAll(messages);
        }
        return result;
    }

    public List<Message> getAllMessagesFromUser(User u) {
        return userMesgs.getOrDefault(u, new ArrayList<>());
    }

    public List<Message> getAllMessagesFromDate(String date) {
        List<Message> result = new ArrayList<>();
        for (List<Message> messages : userMesgs.values()) {
            for (Message m : messages) {
                if (m.getCreationDate().equals(date)) {
                    result.add(m);
                }
            }
        }
        return result;
    }
}

