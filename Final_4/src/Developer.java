public class Developer extends Employee {

    public Developer(int employeeId, String name) {

        // Calling parent constructor
        super(employeeId, name);
    }


    // ==========================================
    // NORMAL METHOD
    // ==========================================

    // This is allowed because work() is NOT final.
    @Override
    public void work() {

        System.out.println(
                name + " is writing Java code."
        );
    }


    // ==========================================
    // FINAL METHOD
    // ==========================================

    // ❌ NOT ALLOWED
    //
    // @Override
    // public void displayEmployeeId() {
    //
    //     System.out.println("Something");
    // }
    //
    // Why?
    //
    // Because displayEmployeeId() is final
    // in the Employee class.
}