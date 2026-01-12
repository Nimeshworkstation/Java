package DSA;

import java.util.Iterator;
import java.util.ArrayList;

public class First {

    static ArrayList<Integer> getAlternate(int[] items) {
        ArrayList<Integer> result = new ArrayList<Integer>();

        for (int i = 0; i < items.length; i += 2) {
            int item = items[i];
            result.add(item);

        }
        return result;

    }

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };

        ArrayList<Integer> mylist = getAlternate(arr);
        System.out.println(mylist);

    }

}
