package Sorting;

public class QuickSort {

    public static int partition(int arr[], int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

    }

    public static void QuickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivot = partition(arr, low, high);
            QuickSort(arr, low, pivot - 1);
            QuickSort(arr, pivot + 1, high);
        }

    }

    public static void main(String[] args) {

        int[] numberArray = { 2, 5, 3, 1, 6, 4, 5 };
        QuickSort(numberArray, 0, numberArray.length - 1);
        // for (int i : result) {
        // System.out.println(i);

        // }

    }
}