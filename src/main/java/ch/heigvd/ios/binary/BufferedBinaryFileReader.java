package ch.heigvd.ios.binary;

import ch.heigvd.ios.Readable;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * A class that reads binary files. This implementation reads the file using a buffered input
 * stream. It manages the input stream and the buffered input stream properly with a
 * try-with-resources block.
 */
public class BufferedBinaryFileReader implements Readable {

  @Override
  public void read(String filename) {

      try (InputStream is = new FileInputStream(filename);
           BufferedInputStream bis = new BufferedInputStream(is)) {

          int b;
          while ((b = bis.read()) != -1) {
              System.out.print(b);
          }
          System.out.println();

      } catch (IOException e) {
          System.out.println("Exception reading file : " + e);
      }
  }
}
