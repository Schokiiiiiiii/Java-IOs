package ch.heigvd.ios.binary;

import ch.heigvd.ios.Writable;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * A class that writes binary files. This implementation writes the file byte per byte. It manages
 * the file output stream properly with a try-catch-finally block.
 */
public class BinaryFileWriter implements Writable {

    @Override
    public void write(String filename, int sizeInBytes) {

        try (OutputStream os = new FileOutputStream(filename)) {
            for (int i = 0; i < sizeInBytes; i++) {
                os.write(i);
            }
        } catch (IOException e) {
            System.out.println("Exception while writing to file: " + e);
        }
    }
}
