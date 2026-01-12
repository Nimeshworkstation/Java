package Error;

import java.util.InputMismatchException;
import java.util.Scanner;

public class First {

    public float division() {
        Scanner scan = new Scanner(System.in);
        int number1, number2;

        try {
            System.out.println("Enter number One");
            number1 = scan.nextInt();
            System.out.println("Enter the number Two");
            number2 = scan.nextInt();
            return number1 / number2;

        } catch (InputMismatchException e) {
            System.out.println("==============INPUTMISMATCHERROR============");
            System.out.println(e);
            return 0;

        } catch (ArithmeticException e) {
            System.out.println("============ZERODIVISIONERROR============");
            System.out.println("Divison by Zero Exception occured here and handled now  gracefully !!");
            return 0;
        } finally {
            System.out.println("Finally is executed");
        }
    }

    public static void main(String[] args) {
        First obj1 = new First();
        obj1.division();

    }

}
