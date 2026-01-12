package Interface;

import java.util.Scanner;

enum Level {
    SUN("sunday"),
    MON("Monday"),
    TUE("Tuesday"),
    WED("Wednesday"),
    THRU("Thrusday"),
    FRI("Friday"),
    SAT("Saturday"),
    INV("Invalid Day");

    private String description;

    private Level(String description) {
        this.description = description;
    }

    public String getDesc() {
        return this.description;
    }
}

public class enumerationClass {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = scan.nextInt();
        switch (number) {
            case 1:
                System.out.println(Level.SUN.getDesc());
                break;
            case 2:
                System.out.println(Level.MON.getDesc());
                break;
            case 3:
                System.out.println(Level.TUE.getDesc());
                break;
            case 4:
                System.out.println(Level.WED.getDesc());
                break;
            case 5:
                System.out.println(Level.THRU.getDesc());
                break;
            case 6:
                System.out.println(Level.FRI.getDesc());
                break;
            case 7:
                System.out.println(Level.SAT.getDesc());
                break;

            default:
                System.out.println(Level.INV.getDesc());
                break;
        }
    }

}
