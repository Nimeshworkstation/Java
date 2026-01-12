package FileStream;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.FileOutputStream;

public class First {
    public static void main(String[] args) {

        try (FileInputStream inputstream = new FileInputStream("Nimesh.txt");
                FileOutputStream outputstream = new FileOutputStream("New.txt");) {

            while (inputstream.read() != -1) {
                int i = inputstream.read();
                System.out.println(i);

            }
            while (inputstream.read() != -1) {
                int i = inputstream.read();
                outputstream.write(i);

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
