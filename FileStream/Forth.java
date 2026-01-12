package FileStream;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class Forth {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("Nimesh.txt"));
                BufferedWriter writer = new BufferedWriter(new FileWriter("New.txt", true))) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line + "--->>");
                writer.write(line);
                writer.newLine();

            }

        } catch (IOException e) {
            e.printStackTrace();
            // TODO: handle exception
        }

    }

}
