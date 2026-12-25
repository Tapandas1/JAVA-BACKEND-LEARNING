public class Employee {

    // =========================================
    // STATIC VARIABLE
    // =========================================

    // Shared by ALL Employee objects.
    static String company = "TCS";

    // =========================================
    // INSTANCE VARIABLE
    // =========================================

    // Every Employee object has its own name.
    String name;

    // Constructor
    public Employee(String name) {
        this.name = name;
    }

    // Instance method
    public void displayEmployee() {

        System.out.println(
                name + " works at " + company
        );
    }

    // Static method
    public static void displayCompany() {

        System.out.println(
                "Company: " + company
        );
    }
}