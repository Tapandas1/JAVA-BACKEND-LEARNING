// INHERITANCE
// Developer inherits properties and methods from Employee.
//
// INTERFACE
// Developer also agrees to follow the EmployeeBenefits contract.
public class Developer extends Employee implements EmployeeBenefits {

    private String programmingLanguage;

    // CONSTRUCTOR
    public Developer(
            int id,
            String name,
            double salary,
            String programmingLanguage
    ) {

        // Calls the parent Employee constructor.
        super(id, name, salary);

        this.programmingLanguage = programmingLanguage;
    }

    // POLYMORPHISM
    // We are overriding the abstract work() method
    // from the Employee class.
    //So @Override tells Java that the Developer.work() method is supposed to override the Employee.work() method.
    @Override
    public void work() {
        System.out.println(
                getName() + " is developing software using "
                        + programmingLanguage
        );
    }

    // INTERFACE METHOD
    // EmployeeBenefits requires this method.
    @Override
    public void provideBenefits() {
        System.out.println(
                getName() + " receives developer benefits."
        );
    }
}