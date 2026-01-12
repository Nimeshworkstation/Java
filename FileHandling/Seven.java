import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.io.FileWriter;

public class Seven {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your name to save in file: ");
        String name = scan.nextLine();
        try {
            FileWriter writer = new FileWriter("Nimesh.txt");
            writer.write(name);
            writer.close();
            File newFile = new File("Nimesh.txt");
            Scanner reader = new Scanner(newFile);
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
            System.out.println(data);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}