import java.util.ArrayList;
import java.util.List;

public class LambdaExample {

    static class Employee {

        int id;
        String name;
        double salary;

        Employee(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return id + " - " + name + " - " + salary;
        }
    }

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Rahul", 40000));
        employees.add(new Employee(102, "Amit", 60000));
        employees.add(new Employee(103, "Raj", 80000));
        employees.add(new Employee(104, "Priya", 70000));


        // =====================================================
        // NORMAL LOOP
        // =====================================================

        for (Employee employee : employees) {

            System.out.println(employee);
        }


        // =====================================================
        // LAMBDA
        // =====================================================

        employees.forEach(
                employee -> System.out.println(employee)
        );


        /*
        Lambda:

        employee -> System.out.println(employee)

        employee
        ↓
        parameter

        ->
        ↓
        Lambda operator

        System.out.println(employee)
        ↓
        action
        */


        // =====================================================
        // LAMBDA WITH CONDITION
        // =====================================================

        employees.forEach(employee -> {

            if (employee.salary > 50000) {

                System.out.println(
                        employee.name
                );
            }
        });
    }
}