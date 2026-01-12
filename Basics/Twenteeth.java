import java.util.Scanner;

public class Twenteeth {

    static int add(int a, int b) {
        return a + b;
    }

    static int sub(int a, int b) {
        return a - b;
    }

    static float div(float a, float b) {
        return a / b;
    }

    static float mul(float a, float b) {
        return a * b;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("what's x ? ");
        int numOne = scan.nextInt();
        System.out.print("What's y ? ");
        int numTwo = scan.nextInt();

        System.out.println("Addition is: " + add(numOne, numTwo));
        System.out.println("Subraction is: " + sub(numOne, numTwo));
        System.out.println("Division is: " + div(numOne, numTwo));
        System.out.println("Multiplication is: " + mul(numOne, numTwo));

        scan.close();

    }

}
