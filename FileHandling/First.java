package FileHandling;

import java.io.File;
import java.io.IOException;

public class First {
    public static void main(String[] args) {
        File obj = new File("myfile.txt");
        try {
            if (obj.createNewFile()) {
                System.out.println("File Created !!!");
            } else {
                System.out.println("File Exists !!");
            }
        } catch (IOException e) {
            System.out.println("An error has occurred !!!");
            e.printStackTrace();
        }

    }

}
