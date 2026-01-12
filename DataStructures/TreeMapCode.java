package DataStructures;

import java.util.TreeMap;
import java.util.HashMap;
import java.util.Map;

public class TreeMapCode {
    public static void main(String[] args) {
        HashMap<String, String> country = new HashMap<String, String>();
        TreeMap<String, String> Tcountry = new TreeMap<String, String>();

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

    }

}
