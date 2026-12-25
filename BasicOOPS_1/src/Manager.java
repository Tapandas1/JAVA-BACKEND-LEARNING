// INHERITANCE
// Manager is also an Employee.
public class Manager extends Employee implements EmployeeBenefits {

    private int teamSize;

    // CONSTRUCTOR
    public Manager(
            int id,
            String name,
            double salary,
            int teamSize
    ) {

        // Calling parent constructor.
        super(id, name, salary);

        this.teamSize = teamSize;
    }

    // POLYMORPHISM
    // Manager has its own implementation of work().
    @Override
    public void work() {
        System.out.println(
                getName() + " is managing a team of "
                        + teamSize + " employees."
        );
    }

    // INTERFACE METHOD
    @Override
    public void provideBenefits() {
        System.out.println(
                getName() + " receives manager benefits."
        );
    }
}