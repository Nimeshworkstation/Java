package FileHandling;

import java.io.File;


public class Nine {
    public static void main(String[] args) {
        try {

            File newFile = new File("Nimesh.txt");
            if (newFile.delete()) {

                System.out.println("File Deleted !!!");
            } else {

                System.out.println("Some thing error occured ");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
