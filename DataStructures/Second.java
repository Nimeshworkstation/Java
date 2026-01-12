package DataStructures;

import java.util.HashSet;

public class Second {
    public static void main(String[] args) {

        HashSet<String> fruits = new HashSet<String>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Banana");

        for (String item : fruits) {
            System.out.println(item);

        }

    }

}
