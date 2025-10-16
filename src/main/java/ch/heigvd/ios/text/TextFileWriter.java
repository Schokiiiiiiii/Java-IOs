package ch.heigvd.ios.text;

import ch.heigvd.ios.Writable;

import java.io.IOException;
import java.io.Writer;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;

/**
 * A class that writes text files. This implementation write the file byte per byte. It manages the
 * file writer properly with a try-catch-finally block.
 */
public class TextFileWriter implements Writable {

  @Override
  public void write(String filename, int sizeInBytes) {

      try (Writer writer = new FileWriter(filename, StandardCharsets.UTF_8)) {

          for (int i = 0; i < sizeInBytes; i++) {
              writer.write(i);
          }

      } catch (IOException e) {
          System.out.println("Error while trying to write file: " + e);
      }
  }
}
