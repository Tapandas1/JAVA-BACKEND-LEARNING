public class Employee {

    // ==========================================
    // 1. FINAL VARIABLE
    // ==========================================

    // final means:
    // Once employeeId gets a value,
    // we cannot assign another value to it.
    final int employeeId;

    String name;


    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public Employee(int employeeId, String name) {

        // We can assign a final variable inside
        // the constructor ONCE.
        this.employeeId = employeeId;

        this.name = name;
    }


    // ==========================================
    // 2. FINAL METHOD
    // ==========================================

    // final method means:
    // A child class CANNOT override this method.
    public final void displayEmployeeId() {

        System.out.println(
                "Employee ID: " + employeeId
        );
    }


    // Normal method
    // A child class CAN override this method.
    public void work() {

        System.out.println(
                name + " is working."
        );
    }
}