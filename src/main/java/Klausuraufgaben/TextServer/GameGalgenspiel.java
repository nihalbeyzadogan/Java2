package Klausuraufgaben.TextServer;

public class GameGalgenspiel implements Spiel {
    private boolean isRunning = true;

    @Override
    public void reset() {
        isRunning = true;
    }

    @Override
    public String initGameString() {
        return "start";
    }

    @Override
    public String welcomeString() {
        return "Willkommen beim Galgenmännchen!";
    }

    @Override
    public String handleInput(String input) {
        if (input.equalsIgnoreCase("quit")) {
            isRunning = false;
            return "Spiel beendet.";
        }
        return "Sie haben eingegeben: " + input;
    }

    @Override
    public boolean running() {
        return isRunning;
    }
}
