package FileStream;

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Third {
    public static void main(String[] args) {

        try (BufferedReader bReader = new BufferedReader(new FileReader("Nimesh.txt"))) {
            String line;
            while ((line = bReader.readLine()) != null) {

                System.out.println(line);
            }

        } catch (IOException e) {
            // TODO: handle exception
            e.printStackTrace();
        }

    }

}
