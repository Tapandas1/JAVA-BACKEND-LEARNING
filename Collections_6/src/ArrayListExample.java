import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {

    public static void main(String[] args) {

        /*
        ========================================================
                         ARRAYLIST
        ========================================================

        ArrayList is an implementation of the List interface.

        Main characteristics:

        1. Maintains insertion order
        2. Allows duplicates
        3. Allows null values
        4. Supports index-based access
        5. Dynamic size

        Common industry use:

        List<Employee> employees
        List<User> users
        List<Order> orders
        */

        List<String> employees = new ArrayList<>();


        // =====================================================
        // add()
        // =====================================================

        employees.add("Rahul");
        employees.add("Amit");
        employees.add("Raj");

        // Duplicate is allowed
        employees.add("Rahul");

        System.out.println(employees);


        // =====================================================
        // get()
        // =====================================================

        // Index starts from 0

        System.out.println(
                employees.get(0)
        );


        // =====================================================
        // set()
        // =====================================================

        // Replace value at index 1

        employees.set(1, "Suresh");

        System.out.println(employees);


        // =====================================================
        // remove()
        // =====================================================

        // Remove using index

        employees.remove(2);

        System.out.println(employees);


        // Remove using value

        employees.remove("Rahul");

        System.out.println(employees);


        // =====================================================
        // contains()
        // =====================================================

        System.out.println(
                employees.contains("Suresh")
        );


        // =====================================================
        // size()
        // =====================================================

        System.out.println(
                "Size: " + employees.size()
        );


        // =====================================================
        // isEmpty()
        // =====================================================

        System.out.println(
                "Empty: " + employees.isEmpty()
        );


        // =====================================================
        // indexOf()
        // =====================================================

        System.out.println(
                "Index: " +
                        employees.indexOf("Suresh")
        );


        // =====================================================
        // Loop
        // =====================================================

        for (String employee : employees) {

            System.out.println(
                    "Employee: " + employee
            );
        }


        // =====================================================
        // clear()
        // =====================================================

        employees.clear();

        System.out.println(employees);
    }
}