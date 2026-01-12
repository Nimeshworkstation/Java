package DSA;

import java.util.ArrayList;

public class Forth {

    // public static int getLarge(int[] array) {
    // int large = array[0];

    // for (int i = 1; i < array.length; i++) {
    // if (array[i] > large) {
    // large = array[i];
    // }
    // }
    // return large;
    // }
    public static int getLarge(int[] array, int counter, int large) {
        if (!(counter >= array.length)) {
            if (array[counter] > large) {
                return getLarge(array, counter + 1, array[counter]);
            }
            return getLarge(array, counter + 1, large);

        }
        return large;

    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 44, 50, 99, 3, 7, 900 };
        int large = nums[0];
        int counter = 0;
        int result = getLarge(nums, counter, large);
        System.out.println(result);

    }

}
