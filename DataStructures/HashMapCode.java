package DataStructures;

import java.util.HashMap;
import java.util.Map;
import java.util.Collections;

public class HashMapCode {
    public static void main(String[] args) {
        HashMap<String, String> country = new HashMap<String, String>();

        country.put("Japan", "Tokyo");
        country.put("France", "Paris");
        country.put("Brazil", "Brasília");
        country.put("Egypt", "Cairo");
        country.put("Canada", "Ottawa");
        country.put("Australia", "Canberra");
        System.out.println(country);

        Map<String, String> sortedcountry = new HashMap<String, String>(country);

        System.err.println(sortedcountry);

    }

}
