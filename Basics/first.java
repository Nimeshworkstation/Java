import java.util.Scanner;

public class first {
    public static void main(String args[]) {
        System.out.println("Enter your name: ");
        Scanner scan = new Scanner(System.in);
        String userName = scan.nextLine(); // Read user input
        System.out.println("Hello" + userName + " world" + "15");
        scan.close();
        System.out.println(25 * 25);
        // this is single line comment
        /* this is double line or multiline comment */

    }
}
