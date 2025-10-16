package ch.heigvd.ios.binary;

import ch.heigvd.ios.Readable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * A class that reads binary files. This implementation reads the file byte per byte. It manages the
 * file input stream properly with a try-catch-finally block.
 */
public class BinaryFileReader implements Readable {

    @Override
    public void read(String filename) {

        InputStream fis =  null;

        /*
        Yes I used the normal try and yes it is insanely painful
         */

        try {
          fis = new FileInputStream(filename);

          // -1 indicates the end of the file
          int b;
          while ((b = fis.read()) != -1) {
              System.out.print(b);
          }
          System.out.println();
        } catch (IOException e) {
            System.out.println("Exception reading file: " + e);
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    System.out.println("Exception closing file: " + e);
                }
            }
        }
    }
}
