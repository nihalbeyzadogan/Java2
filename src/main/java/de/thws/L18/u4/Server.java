package de.thws.L18.u4;

import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.zip.GZIPInputStream;

public class Server {
    public static void main(String[] args) {
        final int PORT = 5555;

        try (ServerSocket socket = new ServerSocket(PORT);
             Socket client = socket.accept();
             InputStream is = client.getInputStream();
             GZIPInputStream gzipis = new GZIPInputStream(is)) {

            System.out.println(new String (gzipis.readAllBytes()));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
