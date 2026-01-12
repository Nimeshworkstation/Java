package DataStructures;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class ArrayListCode {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        List<Integer> number = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            number.add(i);
        }
        cars.add("mercedes");
        cars.add("porche");
        cars.add("Bmw");
        cars.add("opel");
        cars.add("Audi");

        System.out.println(cars);
        System.out.println(cars.size());
        cars.remove(2);
        System.out.println(cars.size());
        cars.add(2, "MMW");
        System.out.println(cars.size());
        System.out.println(cars);
        cars.set(0, "Mercedes Benz");
        System.out.println(cars);
        cars.removeFirst();
        System.out.println(cars);
        cars.clear();
        System.out.println(cars);
        cars.add("mercedes");
        cars.add("porche");
        cars.add("Bmw");
        cars.add("opel");
        cars.add("Audi");

        for (String items : cars) {
            System.out.println(items);

        }
        Collections.sort(cars);
        System.out.println(cars);
        System.out.println(number);

    }

}
