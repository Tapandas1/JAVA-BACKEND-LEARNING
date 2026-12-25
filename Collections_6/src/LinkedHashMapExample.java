import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {

    public static void main(String[] args) {

        /*
        ========================================================
                       LINKEDHASHMAP
        ========================================================

        LinkedHashMap is similar to HashMap.

        Main difference:

        HashMap
        → no guaranteed insertion order

        LinkedHashMap
        → maintains insertion order
        */


        Map<Integer, String> employees =
                new LinkedHashMap<>();


        employees.put(103, "Raj");
        employees.put(101, "Rahul");
        employees.put(102, "Amit");


        System.out.println(employees);


        /*
        Output maintains insertion order:

        103 → Raj
        101 → Rahul
        102 → Amit
        */


        // Loop

        for (Map.Entry<Integer, String> entry
                : employees.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " → "
                            + entry.getValue()
            );
        }
    }
}