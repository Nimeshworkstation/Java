package DataStructures;

import java.util.LinkedHashSet;
import java.util.TreeSet;
import java.util.Set;
import java.util.HashSet;

public class LinkedHashSetCode {
    public static void main(String[] args) {
        LinkedHashSet<String> LHcars = new LinkedHashSet<String>();
        TreeSet<String> Tcars = new TreeSet<String>();
        HashSet<String> Hcars = new HashSet<String>();

        LHcars.add("mercedes");
        LHcars.add("volvo");
        LHcars.add("Porche");
        LHcars.add("zweit");
        LHcars.add("opal");
        LHcars.add("BMW");

        System.out.println(LHcars);

        Tcars.add("mercedes");
        Tcars.add("volvo");
        Tcars.add("Porche");
        Tcars.add("zweit");
        Tcars.add("opal");
        Tcars.add("BMW");

        System.out.println(Tcars);

        Hcars.add("mercedes");
        Hcars.add("volvo");
        Hcars.add("Porche");
        Hcars.add("zweit");
        Hcars.add("opal");
        Hcars.add("BMW");

        System.out.println(Hcars);

    }

}
