import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ComparatorExample {

    static class Employee {

        int id;
        String name;
        double salary;

        Employee(
                int id,
                String name,
                double salary
        ) {

            this.id = id;
            this.name = name;
            this.salary = salary;
        }


        @Override
        public String toString() {

            return id
                    + " - "
                    + name
                    + " - "
                    + salary;
        }
    }


    public static void main(String[] args) {

        List<Employee> employees =
                new ArrayList<>();

        employees.add(
                new Employee(
                        103,
                        "Raj",
                        60000
                )
        );

        employees.add(
                new Employee(
                        101,
                        "Rahul",
                        80000
                )
        );

        employees.add(
                new Employee(
                        102,
                        "Amit",
                        50000
                )
        );


        // =====================================================
        // SORT BY ID
        // =====================================================

        employees.sort(
                Comparator.comparingInt(
                        employee -> employee.id
                )
        );

        System.out.println(
                "Sorted by ID:"
        );

        System.out.println(employees);


        // =====================================================
        // SORT BY NAME
        // =====================================================

        employees.sort(
                Comparator.comparing(
                        employee -> employee.name
                )
        );

        System.out.println(
                "Sorted by Name:"
        );

        System.out.println(employees);


        // =====================================================
        // SORT BY SALARY
        // =====================================================

        employees.sort(
                Comparator.comparingDouble(
                        employee -> employee.salary
                )
        );

        System.out.println(
                "Sorted by Salary:"
        );

        System.out.println(employees);


        // =====================================================
        // DESCENDING SALARY
        // =====================================================

        employees.sort(
                Comparator.comparingDouble(
                        (Employee employee)
                                -> employee.salary
                ).reversed()
        );

        System.out.println(
                "Salary descending:"
        );

        System.out.println(employees);
    }
}