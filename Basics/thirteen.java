import java.util.ArrayList;
import java.util.Scanner;

public class thirteen {
    public static void main(String[] args) {
        // String cars[] = { "BMW", "Volkswagen", "Porsche", "Audi", "Mercedes" };
        // for (String car : cars) {
        // System.out.print(car + " ");

        // }
        // int numbers[] = { 10, 20, 30, 40, 50 };
        // for (int num : numbers) {
        // System.out.print(num + ",");
        // }

        // for (int i = 0; i < 100; i += 2) {
        // System.out.print(i + " ,");
        // }
        int count = 0;

        // for (int i = 2; i < 100; i++) {
        // for (int j = 2; j <= i; j++) {
        // if ((i % 2 != 0)) {
        // if (i % j == 0) {
        // count += 1;
        // }
        // }
        // if (count > 1) {
        // break;
        // }

        // }
        // if (count == 1) {
        // System.out.println(i);
        // }
        // count = 0;
        // }
        int fact = 1;
        Scanner scan = new Scanner(System.in);
        System.out.print("What's x: ");
        int num = scan.nextInt();
        for (int i = num; i > 0; i--) {
            fact = fact * i;
        }
        scan.close();
        System.out.println(fact);

    }

}
