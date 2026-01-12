package Error;

import java.util.Scanner;

class MyOwnException extends Exception {
    MyOwnException(String message) {
        super(message);
    }
}

public class Third {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter age: ");
        int num = scan.nextInt();

        try {
            if (num < 10) {
                throw new MyOwnException("My own Exception thrown");
            }
        } catch (MyOwnException e) {
            System.out.println("hellow world");
            System.out.println(e);
        }

    }

}
