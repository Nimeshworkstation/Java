package DataStructures;

import java.util.Iterator;
import java.util.HashSet;

public class IteratorCode {
    public static void main(String[] args) {
        HashSet<String> cars = new HashSet<String>();

        cars.add("volvo");
        cars.add("mercedes benz");
        cars.add("AUDI");

        Iterator<String> it = cars.iterator();
        while (it.hasNext()) {
            String name = it.next();
            System.out.println(name);

        }
    }

}
