import java.util.Scanner;

public class Tenth {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        int day;
        System.out.println("=== Day of Week Finder ===");
        System.out.println("Enter 1-7 for days, 0 to exit");
        do {
            System.out.print("\nEnter number (1=Sunday, 7=Saturday): ");
            day = scan.nextInt();
            switch (day) {
                case 1:
                    System.out.println("Sunday");
                    break;
                case 2:
                    System.out.println("Monday");
                    break;
                case 3:
                    System.out.println("Tuesday");
                    break;
                case 4:
                    System.out.println("Wednesday");
                    break;
                case 5:
                    System.out.println("Thrusday");
                    break;
                case 6:
                    System.out.println("Friday");
                    break;
                case 7:
                    System.out.println("Saturday");
                    break;
                case 0:
                    System.out.print("The program will be terminated ....");
                    break;
                default:
                    System.out.println("Invalid Input");
                    break;

            }
        } while (day != 0);

    }

}
