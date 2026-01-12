package Interface;

import java.util.Scanner;

public class enumeration {

    enum days {
        SUNDAY, MONDAY, TUESDAY, THRUSDAY, WEDNESDAY, FRIDAY, SATURDAY

    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the number from 1 to 7: ");
        int num = scan.nextInt();
        switch (num) {
            case 1:
                System.out.println(days.SUNDAY);
                break;
            case 2:
                System.out.println(days.MONDAY);
                break;
            case 3:
                System.out.println(days.TUESDAY);
                break;
            case 4:
                System.out.println(days.WEDNESDAY);
                break;

            default:
                System.out.println("invalid");
                break;
        }

        for (days day : days.values()) {
            System.out.println(day);

        }

    }

}
