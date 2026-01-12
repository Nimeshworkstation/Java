package Error;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Second {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String[] names = new String[3];
        String myself[] = { "Nimesh", "Ghimire" };
        // System.out.println("Enter the age: ");
        // int age = scan.nextInt();
        // if (age < 18) {
        // throw new ArithmeticException("Access Denied");
        // }
        System.out.print("Enter the name again: ");
        String name = scan.nextLine();
        try {
            myself[2] = name;

        } catch (Exception e) {
            System.out.println("Hello world");
        }

        System.out.println("Program at end ");
    }

}
