package DataStructures;

import java.util.HashMap;

public class Third {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<Integer, String>();
        HashMap<String, String> country = new HashMap<String, String>();

        students.put(1, "Nimesh");
        students.put(1, "Nimesh");
        students.put(2, "Niket");

        country.put("Germany", "Berlin");
        country.put("England", "London");
        country.put("Australia", "Sydney");

        for (String land : country.keySet()) {
            System.out.println(land + " has capital " + country.get(land));
        }

    }

}
