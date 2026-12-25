import java.util.Set;
import java.util.TreeSet;

public class TreeSetExample {

    public static void main(String[] args) {

        /*
        ========================================================
                          TREESET
        ========================================================

        TreeSet:

        1. Does not allow duplicates
        2. Maintains sorted order
        3. Uses a tree-based data structure
        4. Generally does not allow null
           for natural ordering

        Example:

        Input:

        50
        10
        30
        20

        Output:

        10
        20
        30
        50
        */


        Set<Integer> numbers =
                new TreeSet<>();


        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        // Duplicate ignored
        numbers.add(30);


        System.out.println(numbers);


        // =====================================================
        // First element
        // =====================================================

        System.out.println(
                "First: " +
                        ((TreeSet<Integer>) numbers).first()
        );


        // =====================================================
        // Last element
        // =====================================================

        System.out.println(
                "Last: " +
                        ((TreeSet<Integer>) numbers).last()
        );
    }
}