import java.util.Scanner;

public class Third {

    public static int area(int length, int breadth) {
        int area = length * breadth;
        return area;
    }

    public static void main(String args[]) {

        // String studentName = "Nimesh Ghimire";
        // int studentID = 15;
        // int studentAge = 32;
        // float studentFee = 75.25f;
        // char studentGrade = 'A';

        // System.err.println("Student Name: " + studentName);
        // System.out.println("Student id: " + studentID);
        // System.out.println("Student Age: " + studentAge);
        // System.out.println("Student Fee: " + studentFee);
        // System.out.println("Student Grade: " + studentGrade);
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the length: ");
        int length = scan.nextInt();
        System.out.println("Enter the breadth: ");
        int breadth = scan.nextInt();
        int area = length * breadth;
        System.out.println("The area of Rectangle is : " + area);
        System.out.println(area(length, breadth));
        scan.close();
    }
}
