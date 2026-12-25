public class Main {

    public static void main(String[] args) {

        // ==========================================
        // FINAL VARIABLE
        // ==========================================

        Employee employee =
                new Employee(101, "Rahul");

        System.out.println(
                "Employee ID: " + employee.employeeId
        );

        // ❌ NOT ALLOWED
        //
        // employee.employeeId = 102;
        //
        // employeeId is final.
        // Once it was assigned 101,
        // we cannot assign another value.


        // ==========================================
        // FINAL METHOD
        // ==========================================

        employee.displayEmployeeId();

        // displayEmployeeId() cannot be overridden
        // by Developer.


        // ==========================================
        // NORMAL METHOD
        // ==========================================

        Developer developer =
                new Developer(102, "Amit");

        // Developer has overridden work().
        developer.work();

        // Developer inherited displayEmployeeId()
        // from Employee because it cannot override it.
        developer.displayEmployeeId();
    }
}