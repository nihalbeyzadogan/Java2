package de.thws.L17;

import java.io.*;
import java.util.Scanner;


public class Zeitmessung {
    public static void copyUnbuffered(String path) throws FileNotFoundException {
        try(FileInputStream fis = new FileInputStream(path)) {
            FileOutputStream fos = new FileOutputStream("target/unbufferedOutput");
            int content;

            while ((content = fis.read()) != -1) {
                fos.write(content);
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public static void copyBuffered(String path) throws FileNotFoundException {
        try(FileInputStream fis = new FileInputStream(path)) {
            FileOutputStream fos = new FileOutputStream("target/bufferedO");
            BufferedOutputStream bos = new BufferedOutputStream(fos);
            int content;
            while ((content = fis.read()) != -1) { //kontr. path is null o. was
                bos.write(content);
            }
            bos.flush(); //flush --> puffer leeren und speichern
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public static void copyUnbufferedArray(String path) throws FileNotFoundException {
        try(FileInputStream fis = new FileInputStream(path)) {
            FileOutputStream fos = new FileOutputStream("target/unbufferedArrayO");
            byte[] contents;

            while ((contents = fis.readNBytes(1024)).length > 0) {
                fos.write(contents);
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Pfad eingeben:");
        String path = scanner.nextLine();
        scanner.close();

        long totalUnbuffered = 0;
        for (int i = 0; i < 10; i++) {
            long start = System.nanoTime();
            copyUnbuffered(path);
            long end = System.nanoTime();
            totalUnbuffered += (end - start);
        }
        System.out.println("Ungepuffert: " + (totalUnbuffered / 10) + "ms");

        File original = new File(path);
        File copiedUnbuffered = new File("target/unbufferedOutput");
        if (original.length() == copiedUnbuffered.length()) {
            System.out.println("Ungepufferte Kopie: Dateigrößen stimmen überein.");
        } else {
            System.out.println("Ungepufferte Kopie: Dateigrößen stimmen NICHT überein!");
        }

        //----

        long totalBuffered = 0;
        for (int i = 0; i < 10; i++) {
            long start = System.nanoTime();
            copyBuffered(path);
            long end = System.nanoTime();
            totalBuffered += (end - start);
        }
        System.out.println("Gepuffert: " + (totalBuffered / 10) + "ms");

        File copiedBuffered = new File("target/bufferedO");
        if (original.length() == copiedBuffered.length()) {
            System.out.println("Gepufferte Kopie: Dateigrößen stimmen überein.");
        } else {
            System.out.println("Gepufferte Kopie: Dateigrößen stimmen NICHT überein!");
        }

        //----

        long totalUnbufferedArray = 0;
        for (int i = 0; i < 10; i++) {
            long start = System.nanoTime();
            copyUnbufferedArray(path);
            long end = System.nanoTime();
            totalUnbufferedArray += (end - start);
        }
        System.out.println("Ungepuffert mit Array: " + (totalUnbufferedArray / 10) + "ms");

        File copiedUnbufferedArray = new File("target/unbufferedArrayO");
        if (original.length() == copiedUnbufferedArray.length()) {
            System.out.println("Ungepufferte Kopie mit Array: Dateigrößen stimmen überein.");
        } else {
            System.out.println("Ungepufferte Kopie mit Array: Dateigrößen stimmen NICHT überein!");
        }
    }
}
