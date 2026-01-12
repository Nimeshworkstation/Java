package FileHandling;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Four {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your Name and your details: ");
        String details = scan.nextLine();
        try {
            FileWriter obj = new FileWriter("myfile.txt");
            obj.write(details);
            obj.close();          }  
        catch(IOException e){
            e.printStackTrace();
            System.out.println("Some Error Occured");
        }

    }

}
