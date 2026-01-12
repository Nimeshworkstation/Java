import java.util.Scanner;

public class Ninth {
    public static void main(String args[]) {
        boolean isAdmin = false;
        boolean loggedIn = true;
        int securityLevel = 0;
        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.print("Enter your Security level: ");
            securityLevel = scan.nextInt();
            if ((securityLevel < 3) && loggedIn == true) {
                System.out.println("Access Granted !!! Welcome to Hacking System");

            } else if (isAdmin == true && loggedIn == true) {
                System.out.println("Access Granted !!! Welcome to Hacking System");

            }

            else {
                System.out.println("Access Denied !!!");
            }
            scan.close();

        }
    }

}
