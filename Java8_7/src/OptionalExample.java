import java.util.Optional;

public class OptionalExample {

    static class Employee {

        int id;
        String name;

        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return id + " - " + name;
        }
    }


    public static void main(String[] args) {

        // =====================================================
        // 1. Optional with value
        // =====================================================

        Optional<String> name =
                Optional.of("Rahul");


        System.out.println(
                name.isPresent()
        );


        // =====================================================
        // 2. get()
        // =====================================================

        System.out.println(
                name.get()
        );


        // =====================================================
        // 3. Empty Optional
        // =====================================================

        Optional<String> emptyName =
                Optional.empty();


        System.out.println(
                emptyName.isPresent()
        );


        // =====================================================
        // 4. orElse()
        // =====================================================

        String result =
                emptyName.orElse(
                        "Employee Not Found"
                );


        System.out.println(result);


        // =====================================================
        // 5. orElseGet()
        // =====================================================

        String result2 =
                emptyName.orElseGet(
                        () -> "Default Employee"
                );


        System.out.println(result2);


        // =====================================================
        // 6. ifPresent()
        // =====================================================

        name.ifPresent(
                employeeName ->
                        System.out.println(
                                "Name: "
                                        + employeeName
                        )
        );


        // =====================================================
        // 7. Optional with Employee
        // =====================================================

        Optional<Employee> employee =
                findEmployee(101);


        employee.ifPresent(
                emp ->
                        System.out.println(
                                emp.getName()
                        )
        );


        // =====================================================
        // 8. orElse
        // =====================================================

        Employee employee2 =
                findEmployee(999)
                        .orElse(
                                new Employee(
                                        0,
                                        "Not Found"
                                )
                        );


        System.out.println(employee2);
    }


    // Simulating database search
    static Optional<Employee> findEmployee(
            int id
    ) {

        if (id == 101) {

            return Optional.of(
                    new Employee(
                            101,
                            "Rahul"
                    )
            );
        }

        return Optional.empty();
    }
}