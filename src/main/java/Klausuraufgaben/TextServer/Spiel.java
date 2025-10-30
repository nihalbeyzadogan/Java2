package Klausuraufgaben.TextServer;

public interface Spiel {
    void reset();
    String initGameString();
    String welcomeString();
    String handleInput(String input);
    boolean running();
}
