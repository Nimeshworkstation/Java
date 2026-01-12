package Sorting;

public class SelectionSort {
    public static int[] SelectionSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int small = arr[i];
            int smallIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (small > arr[j]){
                        small = arr[j];
                        smallIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[smallIndex];
            arr[smallIndex] = temp;
        }
     return arr;
    }
    
    public static void main(String[] args){

     
        int[] numberArray = { 2, 5, 1, 5, 1, 99, 0, 0, 4, 7, 10, 8, 50 };
        int[] result = SelectionSort(numberArray);
        for (int i : result) {
            System.out.println(i);
        }
    }
}
