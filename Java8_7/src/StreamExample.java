import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamExample {

    static class Employee {

        int id;
        String name;
        String department;
        double salary;

        Employee(
                int id,
                String name,
                String department,
                double salary
        ) {

            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        @Override
        public String toString() {

            return id
                    + " - "
                    + name
                    + " - "
                    + department
                    + " - "
                    + salary;
        }
    }


    public static void main(String[] args) {

        List<Employee> employees =
                new ArrayList<>();

        employees.add(
                new Employee(
                        101,
                        "Rahul",
                        "IT",
                        40000
                )
        );

        employees.add(
                new Employee(
                        102,
                        "Amit",
                        "HR",
                        60000
                )
        );

        employees.add(
                new Employee(
                        103,
                        "Raj",
                        "IT",
                        80000
                )
        );

        employees.add(
                new Employee(
                        104,
                        "Priya",
                        "IT",
                        70000
                )
        );


        // =====================================================
        // 1. forEach()
        // =====================================================

        employees.stream()
                .forEach(
                        employee ->
                                System.out.println(employee)
                );


        // =====================================================
        // 2. filter()
        // =====================================================

        /*
        Get employees whose salary > 50000
        */

        List<Employee> highSalaryEmployees =
                employees.stream()

                        .filter(
                                employee ->
                                        employee.salary > 50000
                        )

                        .collect(
                                Collectors.toList()
                        );


        System.out.println(
                highSalaryEmployees
        );


        // =====================================================
        // 3. FILTER BY DEPARTMENT
        // =====================================================

        List<Employee> itEmployees =
                employees.stream()

                        .filter(
                                employee ->
                                        employee.department
                                                .equals("IT")
                        )

                        .toList();


        System.out.println(
                "IT Employees:"
        );

        System.out.println(itEmployees);


        // =====================================================
        // 4. map()
        // =====================================================

        /*
        map() transforms data.

        Employee
        ↓
        Employee name
        */

        List<String> names =
                employees.stream()

                        .map(
                                employee ->
                                        employee.name
                        )

                        .toList();


        System.out.println(names);


        // =====================================================
        // 5. SORT
        // =====================================================

        List<Employee> sortedEmployees =
                employees.stream()

                        .sorted(
                                (e1, e2) ->
                                        Double.compare(
                                                e1.salary,
                                                e2.salary
                                        )
                        )

                        .toList();


        System.out.println(
                "Sorted by salary:"
        );

        System.out.println(
                sortedEmployees
        );


        // =====================================================
        // 6. COUNT
        // =====================================================

        long count =
                employees.stream()

                        .filter(
                                employee ->
                                        employee.salary > 50000
                        )

                        .count();


        System.out.println(
                "Employees: " + count
        );


        // =====================================================
        // 7. FIND FIRST
        // =====================================================

        Employee firstEmployee =
                employees.stream()
                        .findFirst()
                        .orElse(null);


        System.out.println(
                firstEmployee
        );


        // =====================================================
        // 8. ANY MATCH
        // =====================================================

        boolean hasHighSalary =
                employees.stream()

                        .anyMatch(
                                employee ->
                                        employee.salary > 100000
                        );


        System.out.println(
                hasHighSalary
        );


        // =====================================================
        // 9. ALL MATCH
        // =====================================================

        boolean everyoneAbove30000 =
                employees.stream()

                        .allMatch(
                                employee ->
                                        employee.salary > 30000
                        );


        System.out.println(
                everyoneAbove30000
        );


        // =====================================================
        // 10. REDUCE
        // =====================================================

        double totalSalary =
                employees.stream()

                        .map(
                                employee ->
                                        employee.salary
                        )

                        .reduce(
                                0.0,
                                Double::sum
                        );


        System.out.println(
                "Total Salary: "
                        + totalSalary
        );
    }
}