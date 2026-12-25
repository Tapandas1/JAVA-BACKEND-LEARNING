public class Main {

    public static void main(String[] args) {

        // =========================================
        // STATIC METHOD
        // =========================================

        // No object required.
        Employee.displayCompany();


        // =========================================
        // OBJECT CREATION
        // =========================================

        Employee employee1 =
                new Employee("Rahul");

        Employee employee2 =
                new Employee("Amit");


        // Each object has its own name.
        employee1.displayEmployee();
        employee2.displayEmployee();


        // =========================================
        // STATIC VARIABLE
        // =========================================

        // Access using class name.
        System.out.println(Employee.company);
    }
}