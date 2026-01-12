package FileStream;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.FileOutputStream;

public class Second {
    public static void main(String[] args) {

        try (FileInputStream inputstream = new FileInputStream("Krishna.jpg");
                FileOutputStream outputstream = new FileOutputStream("New.jpg");) {

            // while (inputstream.read() != -1) {
            // int i = inputstream.read();
            // System.out.println(i);

            // }
            int i;
            while ((i = inputstream.read()) != -1) {
                outputstream.write(i);

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
