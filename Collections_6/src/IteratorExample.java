import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorExample {

    public static void main(String[] args) {

        List<String> employees =
                new ArrayList<>();

        employees.add("Rahul");
        employees.add("Amit");
        employees.add("Raj");
        employees.add("Inactive");


        /*
        ========================================================
                           ITERATOR
        ========================================================

        Iterator allows us to traverse a Collection.

        Important methods:

        hasNext()
        next()
        remove()
        */


        Iterator<String> iterator =
                employees.iterator();


        while (iterator.hasNext()) {

            String employee =
                    iterator.next();

            System.out.println(employee);
        }


        // =====================================================
        // REMOVE SAFELY USING ITERATOR
        // =====================================================

        Iterator<String> iterator2 =
                employees.iterator();

        while (iterator2.hasNext()) {

            String employee =
                    iterator2.next();

            if (employee.equals("Inactive")) {

                iterator2.remove();
            }
        }


        System.out.println(employees);
    }
}