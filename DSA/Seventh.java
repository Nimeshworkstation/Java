package DSA;

public class Seventh {
    public static int findZero(int[] arr) {
        int count = 0;
        int len = arr.length;
        for (int i = 0; i < len; i++) {
            if (arr[i] == 0) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] numbers = { 1, 1, 1, 1, 1, 0, 0, 0, 0 };
        int result = findZero(numbers);
        System.out.print(result);

    }

}
