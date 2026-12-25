import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {

    public static void main(String[] args) {

        /*
        ========================================================
                         TREEMAP
        ========================================================

        TreeMap stores key-value pairs
        in SORTED KEY order.

        Example:

        Input:

        103 → Raj
        101 → Rahul
        102 → Amit

        Output:

        101 → Rahul
        102 → Amit
        103 → Raj
        */


        Map<Integer, String> employees =
                new TreeMap<>();


        employees.put(103, "Raj");
        employees.put(101, "Rahul");
        employees.put(102, "Amit");


        System.out.println(employees);


        // =====================================================
        // firstKey()
        // =====================================================

        TreeMap<Integer, String> treeMap =
                new TreeMap<>(employees);

        System.out.println(
                "First key: "
                        + treeMap.firstKey()
        );


        // =====================================================
        // lastKey()
        // =====================================================

        System.out.println(
                "Last key: "
                        + treeMap.lastKey()
        );


        // =====================================================
        // higherKey()
        // =====================================================

        System.out.println(
                "Higher than 101: "
                        + treeMap.higherKey(101)
        );


        // =====================================================
        // lowerKey()
        // =====================================================

        System.out.println(
                "Lower than 102: "
                        + treeMap.lowerKey(102)
        );
    }
}