import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {

    public static void main(String[] args) {

        /*
        ========================================================
                         LINKEDLIST
        ========================================================

        LinkedList implements List and Deque.

        It stores elements as linked nodes.

        Important methods:

        add()
        addFirst()
        addLast()

        remove()
        removeFirst()
        removeLast()

        get()
        */

        LinkedList<String> employees =
                new LinkedList<>();


        // =====================================================
        // Add elements
        // =====================================================

        employees.add("Rahul");
        employees.add("Amit");
        employees.add("Raj");

        System.out.println(employees);


        // =====================================================
        // addFirst()
        // =====================================================

        employees.addFirst("Priya");

        System.out.println(employees);


        // =====================================================
        // addLast()
        // =====================================================

        employees.addLast("Ankit");

        System.out.println(employees);


        // =====================================================
        // getFirst()
        // =====================================================

        System.out.println(
                employees.getFirst()
        );


        // =====================================================
        // getLast()
        // =====================================================

        System.out.println(
                employees.getLast()
        );


        // =====================================================
        // removeFirst()
        // =====================================================

        employees.removeFirst();

        System.out.println(employees);


        // =====================================================
        // removeLast()
        // =====================================================

        employees.removeLast();

        System.out.println(employees);
    }
}