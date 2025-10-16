package ch.heigvd.ios.binary;

import ch.heigvd.ios.Writable;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * A class that writes binary files. This implementation writes the file using a buffered output
 * stream. It manages the file output stream properly with a try-with-resources block.
 */
public class BufferedBinaryFileWriter implements Writable {

  @Override
  public void write(String filename, int sizeInBytes) {

      try (FileOutputStream fos = new FileOutputStream(filename);
           BufferedOutputStream bos = new BufferedOutputStream(fos)) {

          for (int i = 0; i < sizeInBytes; i++)
              bos.write(i);

          bos.flush(); // flush rest of the output

      } catch (IOException e) {
          System.out.println("Error writing the file : " + e);
      }
  }
}
