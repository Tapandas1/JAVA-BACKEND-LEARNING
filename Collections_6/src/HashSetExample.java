import java.util.HashSet;
import java.util.Set;

public class HashSetExample {

    public static void main(String[] args) {

        /*
        ========================================================
                           HASHSET
        ========================================================

        Set does NOT allow duplicate elements.

        HashSet:

        1. No duplicates
        2. Does not guarantee insertion order
        3. Allows one null value
        4. Uses hashing internally

        VERY IMPORTANT:

        HashSet depends on:

        equals()
        hashCode()

        when determining object uniqueness.
        */


        Set<String> employees =
                new HashSet<>();


        // =====================================================
        // Add
        // =====================================================

        employees.add("Rahul");
        employees.add("Amit");
        employees.add("Raj");

        System.out.println(employees);


        // =====================================================
        // Duplicate
        // =====================================================

        employees.add("Rahul");

        /*
        Rahul already exists.

        HashSet will NOT add another Rahul.
        */

        System.out.println(employees);


        // =====================================================
        // contains()
        // =====================================================

        System.out.println(
                employees.contains("Amit")
        );


        // =====================================================
        // remove()
        // =====================================================

        employees.remove("Raj");

        System.out.println(employees);


        // =====================================================
        // size()
        // =====================================================

        System.out.println(
                "Size: " + employees.size()
        );


        // =====================================================
        // Loop
        // =====================================================

        for (String employee : employees) {

            System.out.println(employee);
        }
    }
}