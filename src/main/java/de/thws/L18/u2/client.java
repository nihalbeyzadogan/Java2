package de.thws.L18.u2;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class client {
        public static void main(String[] args) {
            try {
                Socket socket = new Socket("localhost", 12345);
                System.out.println("Verbindung zum server..");

                InputStream inputStream = socket.getInputStream();
                OutputStream outputStream = socket.getOutputStream();
                Scanner scanner = new Scanner(System.in);
                byte[] buffer = new byte[1024];

                while (true) {
                    int bytesRead = inputStream.read(buffer);
                    if (bytesRead == -1){
                        break;
                    }

                    String currentStatus = new String(buffer, 0, bytesRead).trim();
                    System.out.println("Aktueller Status: " + currentStatus);

                    if (currentStatus.equals("WIN") || currentStatus.startsWith("LOSE")) {
                        System.out.println("Spiel beendet.");
                        break;
                    }

                    System.out.print("Buchstabe eingeben: ");
                    String a = scanner.nextLine();

                    outputStream.write(a.getBytes());
                    outputStream.flush();

                    bytesRead = inputStream.read(buffer);
                    if (bytesRead == -1) break;
                    String response = new String(buffer, 0, bytesRead).trim();
                    System.out.println("Server Antwort: " + response);

                    if (response.equals("WIN") || response.startsWith("LOSE")) {
                        System.out.println("Spiel beendet.");
                        break;
                    }
                }
                socket.close();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


