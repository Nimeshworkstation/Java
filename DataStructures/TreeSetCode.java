package DataStructures;

import java.util.TreeSet;
import java.util.Set;
import java.util.HashSet;

public class TreeSetCode {
    public static void main(String[] args) {
        TreeSet<String> cars = new TreeSet<String>();
        Set<String> normalcars = new HashSet<String>();
        Set<String> sortedCars = new HashSet<String>();

        cars.add("volvo");
        cars.add("volvo");
        cars.add("mercedes benz");
        cars.add("AUDI");
        cars.add("Zenzing");
        cars.add("Tesla");
        cars.add("BYD");

        System.out.println("Sorted by default from TreeSet: " + cars);

        normalcars.add("volvo");
        normalcars.add("volvo");
        normalcars.add("mercedes benz");
        normalcars.add("AUDI");
        normalcars.add("Zenzing");
        normalcars.add("Tesla");
        normalcars.add("BYD");

        System.out.println(normalcars);
    }

}
