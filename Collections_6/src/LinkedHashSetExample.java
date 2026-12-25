import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetExample {

    public static void main(String[] args) {

        /*
        ========================================================
                      LINKEDHASHSET
        ========================================================

        LinkedHashSet:

        1. Does NOT allow duplicates
        2. Maintains insertion order
        3. Allows one null value
        4. Uses hashing + linked structure

        Difference:

        HashSet
        → no guaranteed order

        LinkedHashSet
        → maintains insertion order
        */


        Set<String> employees =
                new LinkedHashSet<>();


        employees.add("Rahul");
        employees.add("Amit");
        employees.add("Raj");
        employees.add("Priya");

        // Duplicate ignored
        employees.add("Rahul");


        System.out.println(employees);


        /*
        Output order:

        Rahul
        Amit
        Raj
        Priya

        Same order in which we inserted them.
        */


        // =====================================================
        // Loop
        // =====================================================

        for (String employee : employees) {

            System.out.println(employee);
        }
    }
}