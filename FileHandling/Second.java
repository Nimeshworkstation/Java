package FileHandling;

import java.io.File;
import java.io.IOException;

public class Second {

    public static void main(String[] args) {
        File obj = new File("myfile.txt");
        try {
            if (obj.createNewFile()) {
                 System.out.println("File Created !!");
            }else {
                System.out.println("File Exists ");
             
            }
           
        }catch(IOException e){
            e.printStackTrace();
            System.out.println("Some error occured !!");

        }

    }

}