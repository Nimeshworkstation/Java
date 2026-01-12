public class BubbleSort {
    public static int[] bubbleSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }

        }

        return arr;
    }

    public static void main(String[] args) {

        int[] numberArray = { 2, 5, 1, 5, 1, 99, 0, 0, 4, 7, 10, 8, 50 };
        int[] result = bubbleSort(numberArray);
        for (int i : result) {
            System.out.println(i);

        }

    }
}