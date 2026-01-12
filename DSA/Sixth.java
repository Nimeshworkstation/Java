package DSA;

public class Sixth {
    public static int repeatingFirst(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return i;
                }
            }
        }
        return -1;

    }

    public static void main(String[] args){  
        int[] numbers = { 3, 4, 5, 5, 5, 4 ,3};
        int result = repeatingFirst(numbers);
        System.out.println(result);

    }
}
