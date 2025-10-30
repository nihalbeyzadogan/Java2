package de.thws.L17;


import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Exception {

        public static void main(String[] args) {
//              numberFormat();
// arrayOutOfBounds();
//           nullPointer();
   //         outOfMemory();
//         fileNotFound();
//         arithmetic();
        }

        static void numberFormat() {
        String input = "one";
        int number = Integer.parseInt(input);
        }


        static void arrayOutOfBounds() {
            int[] arr = {1, 2, 3};
            int x = arr[5];
        }

        static void nullPointer() {
            String s = null;
            s.length();
        }

        public static void outOfMemory() {
        int[] hugeArray = new int[Integer.MAX_VALUE];
        }

        static void fileNotFound() {
            try {
                FileInputStream fis = new FileInputStream("nope.txt");
            } catch (FileNotFoundException e) {
                e.printStackTrace();  //(erwartet) : nope.txt (No such file or directory)
            }
        }

        static void arithmetic() {
            int result = 10 / 0;
        }
    }


