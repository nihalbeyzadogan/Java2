package de.thws.L17;

import java.io.FileOutputStream;
import java.io.IOException;

public class OutputStreamDoubler extends OutputStream {

    private FileOutputStream os1;
    private FileOutputStream os2;

    public OutputStreamDoubler(FileOutputStream os1, FileOutputStream os2) {
        this.os1 = os1;
        this.os2 = os2;
    }

    public void close() throws IOException {
        IOException ex1 = null;
        IOException ex2 = null;

        try {
            if (os1 != null) os1.close();
        } catch (IOException e) {
            ex1 = e;
        }

        try {
            if (os2 != null) os2.close();
        } catch (IOException e) {
            ex2 = e;
        }

        if (ex1 != null || ex2 != null) {
            String msg = "";
            if (ex1 != null) msg += "Fehler beim Schließen von s1. ";
            if (ex2 != null) msg += "Fehler beim Schließen von s2.";
            throw new IOException(msg);
        }
    }

    public void write(int b) {
        try {
            os1.write(new byte[]{(byte) b}, 0, 1);
        } catch (IOException e) {
            System.out.println("Fehler beim Schreiben in s1");
            e.printStackTrace();
        }
        try {
            os2.write(new byte[]{(byte) b}, 0, 1);
        } catch (IOException e) {
            System.out.println("Fehler beim Schreiben in s2");
            e.printStackTrace();
        }
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        IOException ex1 = null;
        IOException ex2 = null;

        try {
            os1.write(b, off, len);
        } catch (IOException e) {
            ex1 = e;
            System.out.println("Fehler bei s1");
            e.printStackTrace();
        }

        try {
            os2.write(b, off, len);
        } catch (IOException e) {
            ex2 = e;
            System.out.println("Fehler bei s2");
            e.printStackTrace();
        }

        if (ex1 != null || ex2 != null) {
            throw new IOException("Schreibfehler bei einem Stream");
        }
    }


}
