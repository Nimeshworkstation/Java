import java.util.Scanner;

public class Forth {

    public static int area(int length, int breadth) {
        return length * breadth;
    }

    public static int area(int length, int breadth, int height) {

        return length * breadth * height;
    }

    public static void main(String args[]) {

        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the length: ");
        int length = scan.nextInt();
        System.out.print("Enter the breadth: ");
        int breadth = scan.nextInt();
        System.out.print("Enter the height: ");
        int height = scan.nextInt();
        System.out.println(area(length, breadth));
        System.out.print(area(length, breadth, height));
        scan.close();
    }
}
