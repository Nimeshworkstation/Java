package FileHandling;

import java.io.IOException;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Eight {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the name to append to file: ");
        String name = scan.nextLine();
        try (FileWriter file = new FileWriter("Nimesh.txt", true)) {
            file.write(name);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
