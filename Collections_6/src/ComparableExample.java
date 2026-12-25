import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableExample {

    /*
    ========================================================
                      EMPLOYEE CLASS
    ========================================================
    */

    static class Employee
            implements Comparable<Employee> {

        int id;
        String name;

        Employee(int id, String name) {

            this.id = id;
            this.name = name;
        }


        /*
        compareTo() defines the NATURAL ORDER.

        Here:

        Employee will be sorted by ID.
        */

        @Override
        public int compareTo(Employee other) {

            return Integer.compare(
                    this.id,
                    other.id
            );
        }


        @Override
        public String toString() {

            return id + " - " + name;
        }
    }


    public static void main(String[] args) {

        List<Employee> employees =
                new ArrayList<>();

        employees.add(
                new Employee(103, "Raj")
        );

        employees.add(
                new Employee(101, "Rahul")
        );

        employees.add(
                new Employee(102, "Amit")
        );


        System.out.println(
                "Before sorting:"
        );

        System.out.println(employees);


        // =====================================================
        // SORT
        // =====================================================

        Collections.sort(employees);


        System.out.println(
                "After sorting:"
        );

        System.out.println(employees);
    }
}