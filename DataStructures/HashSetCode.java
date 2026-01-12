package DataStructures;

import java.util.HashSet;

public class HashSetCode {
    public static void main(String[] args) {
        HashSet<String> cars = new HashSet<String>();

        cars.add("volvo");
        cars.add("volvo");
        cars.add("mercedes benz");
        cars.add("AUDI");

        System.out.println(cars);
        cars.remove("AUDI");
        System.out.println(cars);
        cars.add("VW");
        System.out.print(cars.contains("volvo"));
        System.out.println(cars.size());
        cars.clear();
        System.out.println(cars);

    }

}
