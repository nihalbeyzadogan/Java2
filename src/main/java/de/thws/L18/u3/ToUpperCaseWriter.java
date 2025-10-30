package L18.u3;

import java.io.IOException;
import java.io.Writer;

public class ToUpperCaseWriter extends L18.u3.DecoratorWriter implements AutoCloseable {

  public ToUpperCaseWriter(Writer writer)
  {
    this.writer = writer;
  }
  
  public void write(char c) throws IOException
  {
    writer.write(Character.toUpperCase(c));
  }
  
  public void write(char[] c, int off, int len) throws IOException
  {
    for (int i = off; i < off + len; i++)
      write(c[i]);
  }
  
  public void write(String str) throws IOException {
    write(str, 0, str.length());
  }
  
  public void write(String str, int off, int len) throws IOException {
    for (int i = off; i < off + len; i++)
      write(str.charAt(i));
  }
  
  public void flush() throws IOException {
    writer.flush();
  }

  public void close() throws IOException {
    writer.close();
  }
}
