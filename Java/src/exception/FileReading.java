package exception;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReading {

    static void main() {

        try {
            FileReader fr = new FileReader(  "C:\\Users\\dell\\Desktop\\New folder\\invite.txt");

            int ch;

            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }

            fr.close();

        }
        catch (FileNotFoundException fe) {
            System.out.println("File not found!");
        }
        catch (IOException ie) {
            System.out.println("Unable to read the file!");
        }
    }
}
