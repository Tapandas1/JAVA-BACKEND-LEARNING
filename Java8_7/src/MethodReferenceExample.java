import java.util.ArrayList;
import java.util.List;

public class MethodReferenceExample {

    static class Employee {

        int id;
        String name;

        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return id + " - " + name;
        }
    }


    // Normal method
    public static void printEmployee(
            Employee employee
    ) {

        System.out.println(employee);
    }


    public static void main(String[] args) {

        List<Employee> employees =
                new ArrayList<>();

        employees.add(
                new Employee(101, "Rahul")
        );

        employees.add(
                new Employee(102, "Amit")
        );

        employees.add(
                new Employee(103, "Raj")
        );


        // =====================================================
        // LAMBDA
        // =====================================================

        employees.forEach(
                employee ->
                        printEmployee(employee)
        );


        // =====================================================
        // METHOD REFERENCE
        // =====================================================

        employees.forEach(
                MethodReferenceExample::printEmployee
        );


        /*
        Lambda:

        employee ->
                printEmployee(employee)


        Method reference:

        MethodReferenceExample::printEmployee


        ::

        means:

        "Use this existing method."
        */
    }
}