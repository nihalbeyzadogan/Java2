package Klausuraufgaben.TextServer;

import java.io.*;
import java.net.*;

public class TextServer {
    Spiel spiel;

    public TextServer(Spiel spiel) {
        this.spiel = spiel;
        spiel.reset();
    }

    public void start() throws IOException {
        try (ServerSocket ss = new ServerSocket(5000)) {
            while (true) {
                try (Socket connection = ss.accept()) {
                    handleConnection(connection);
                } catch (IOException e) {
                    System.out.println("Client-Verbindung fehlgeschlagen: " + e.getMessage());
                }
            }
        }
    }

    private void handleConnection(Socket connection) throws IOException {
        try (
                BufferedReader fromClient = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                BufferedWriter toClient = new BufferedWriter(new OutputStreamWriter(connection.getOutputStream()))
        ) {
            String line = fromClient.readLine();
            if (line.equals(spiel.initGameString())) {
                writeToClient(toClient, spiel.welcomeString());
                play(fromClient, toClient);
            }
        }
    }

    private void play(BufferedReader fromClient, BufferedWriter toClient) throws IOException {
        do {
            String line = fromClient.readLine();
            if (line == null) break;
            String response = spiel.handleInput(line);
            writeToClient(toClient, response);
        } while (spiel.running());
    }

    protected static void writeToClient(BufferedWriter toClient, String s) throws IOException {
        toClient.write(s);
        toClient.newLine();
        toClient.flush();
    }

    public static void main(String[] args) throws IOException {
        TextServer server = new TextServer(new GameGalgenspiel());
        server.start();
    }
}




