package DataStructures;

import java.util.ArrayList;
import java.util.Iterator;

public class Forth {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<String>();
        students.add("Nimesh");
        students.add("Niket");
        students.add("Madhu");
        students.add("Marco");

        for (String std : students) {
            System.out.println(std);
        }

        Iterator<String> demo = students.iterator();
        while (demo.hasNext()) {
            System.out.println(demo.next());
        }

    }
}