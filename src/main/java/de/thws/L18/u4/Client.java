package de.thws.L18.u4;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.zip.GZIPOutputStream;

public class Client {
        public static void main(String[] args) throws IOException {
            byte[] transferByte = "Hallo Welt\n".getBytes();
            try (Socket client = new Socket("localhost", 5555);
                 OutputStream os = client.getOutputStream();
                 GZIPOutputStream gzip = new GZIPOutputStream(os)) {

                gzip.write(transferByte);
                gzip.flush();
            }
        }
    }

