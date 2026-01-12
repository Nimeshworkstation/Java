package DSA;

import java.util.Scanner;

public class Second {
    public static int Findnum(int number, int[] arr){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==number){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
        System.out.print("Enter the number to search: ");
        int num = scan.nextInt();
        int result = Findnum(num, arr);
        System.out.println(result);

    }

}
