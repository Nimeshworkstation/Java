package DSA;

import java.util.Scanner;

public class Third {
    public static int Findnum(int[] number, int num, int left, int right) {
        if (left > right) {
            return -1;
        }
        int mid = (int) (left + right) / 2;
        int value = number[mid];
        if (num == value) {
            return num;
        } else if (num > value) {
            return Findnum(number, num, mid + 1, right);
        } else {
            return Findnum(number, num, left, mid - 1);
        }

    }

    public static void main(String[] args) {
        int[] number = { 10, 20, 30, 40, 50 };
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter number to search: ");
        int num = scan.nextInt();
        if (!(num > number[number.length - 1] || (num < number[0]))) {
            int left = 0, right = number.length - 1;
            System.out.println(left + "----" + right);
            int result = Findnum(number, num, left, right);
            System.out.println(result);
        }

    }

}
