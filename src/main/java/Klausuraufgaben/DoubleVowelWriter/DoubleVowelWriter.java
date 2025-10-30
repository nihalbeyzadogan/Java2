package Klausuraufgaben.DoubleVowelWriter;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class DoubleVowelWriter  extends Writer {
    FileWriter fileWriter;

    public DoubleVowelWriter(FileWriter fileWriter) throws IOException{
        this.fileWriter=fileWriter;
    }

    @Override
    public void write(int i) throws IOException{
        char c = (char) i;
        fileWriter.write(c);
        if("aeuoiAEUOI".indexOf(c) >= 0){
            fileWriter.write(c);
        }
    }
    @Override
    public void write(char[] cbuf, int off, int len) throws IOException{
        fileWriter.write(cbuf,off,len);
    }
    @Override
    public void flush() throws IOException{
        fileWriter.flush();
    }
    @Override
    public void close() throws IOException{
        fileWriter.close();
    }

    public static void main(String[] args) {
        try(DoubleVowelWriter dvw = new DoubleVowelWriter(new FileWriter("test.txt"))){
            char[] arr = "ich liebe java".toCharArray();
            for(int i = 0; i < arr.length; i++){
                dvw.write(arr[i]);
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
