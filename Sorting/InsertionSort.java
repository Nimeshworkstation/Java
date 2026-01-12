package Sorting;

public class InsertionSort {
    public static int[] InsertionSort(int[] arr) {
        int[] sortedArray = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            sortedArray[i] = arr[i];
            int j = i;
            while (j > 0) {
                if (sortedArray[j] < sortedArray[j - 1]) {
                    int temp = sortedArray[j];
                    sortedArray[j] = sortedArray[j - 1];
                    sortedArray[j - 1] = temp;

                }
                j--;
            }

        }
        return sortedArray;
    }

    public static void main(String[] args) {

        int[] numberArray = { 2, 5, 1, 5, 1, 99, 0, 0, 4, 7, 10, 8, 50 };
        int[] result = InsertionSort(numberArray);
        for (int i : result) {
        System.out.println(i);

        }
    }

}
