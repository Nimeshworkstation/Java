package DataStructures;

import java.util.LinkedList;
import java.util.List;
import java.util.Collections;

public class LinkedListCode {
    public static void main(String[] args) {
        List<String> names = new LinkedList<>();
        LinkedList<String> cars = new LinkedList<String>();

        cars.add("Mercedes Benz");
        cars.add("Porsche");
        cars.add("Audi");
        cars.add("VolksWagen");
        System.out.println(cars);
        cars.set(1, "Demo");
        System.out.println(cars);
        Collections.sort(cars);
        System.out.println(cars);
        Collections.sort(cars, Collections.reverseOrder());
        System.out.println(cars);

    }

}
