package DataStructures;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.LinkedHashMap;

public class LinkedHashMapCode {
    public static void main(String[] args) {
        HashMap<String, String> country = new HashMap<String, String>();
        TreeMap<String, String> Tcountry = new TreeMap<String, String>();
        LinkedHashMap<String, String> Lcountry = new LinkedHashMap<String, String>();

        country.put("Japan", "Tokyo");
        country.put("France", "Paris");
        country.put("Brazil", "Brasília");
        country.put("Egypt", "Cairo");
        country.put("Canada", "Ottawa");
        country.put("Australia", "Canberra");
        System.out.println(country);

        Tcountry.put("Japan", "Tokyo");
        Tcountry.put("France", "Paris");
        Tcountry.put("Brazil", "Brasília");
        Tcountry.put("Egypt", "Cairo");
        Tcountry.put("Canada", "Ottawa");
        Tcountry.put("Australia", "Canberra");
        System.out.println(Tcountry);

        Lcountry.put("Japan", "Tokyo");
        Lcountry.put("France", "Paris");
        Lcountry.put("Brazil", "Brasília");
        Lcountry.put("Egypt", "Cairo");
        Lcountry.put("Canada", "Ottawa");
        Lcountry.put("Australia", "Canberra");
        System.out.println(Lcountry);

        for (String key : country.keySet()) {
            System.out.println(key + "has capital" + country.get(key));

        }

        for (String value : country.values()) {
            System.out.println(value);

        }

    }

}
