import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorExample {

    public static void main(String[] args) {

        List<String> employees =
                new ArrayList<>();

        employees.add("Rahul");
        employees.add("Amit");
        employees.add("Raj");


        /*
        ========================================================
                        LISTITERATOR
        ========================================================

        ListIterator extends Iterator.

        It can move:

        Forward
        Backward

        It also supports:

        add()
        set()
        remove()
        */


        ListIterator<String> iterator =
                employees.listIterator();


        // =====================================================
        // FORWARD
        // =====================================================

        System.out.println("FORWARD:");

        while (iterator.hasNext()) {

            System.out.println(
                    iterator.next()
            );
        }


        // =====================================================
        // BACKWARD
        // =====================================================

        System.out.println("BACKWARD:");

        while (iterator.hasPrevious()) {

            System.out.println(
                    iterator.previous()
            );
        }


        // =====================================================
        // SET
        // =====================================================

        ListIterator<String> iterator2 =
                employees.listIterator();

        while (iterator2.hasNext()) {

            String employee =
                    iterator2.next();

            if (employee.equals("Amit")) {

                iterator2.set("Suresh");
            }
        }


        System.out.println(employees);
    }
}