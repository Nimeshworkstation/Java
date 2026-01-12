package DataStructures;

import java.util.ArrayList;

public class First {
    public static void main(String[] args) {
        ArrayList<String> Fruits = new ArrayList<String>();
        Fruits.add("Apple");
        Fruits.add("Papaya");
        Fruits.add("banana");
        Fruits.add("cherry");
        Fruits.add("Dragon Fruit");

        for (String fruit : Fruits) {
            System.out.println(fruit);

        }
        System.out.println(Fruits.size());

    }

}
