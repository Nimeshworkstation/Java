import java.io.File;
import java.util.Scanner;

public class Six {
    public static void main(String[] args) {
        File obj = new File("myfile.txt");

        try {
            if (obj.exists()) {
                System.out.println(obj.getAbsolutePath());
                System.out.println(obj.canRead());
                System.out.println(obj.canWrite());
                System.out.println(obj.isFile());
                System.out.println(obj.getTotalSpace());
            } else {
                System.out.println("Error occured ");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
