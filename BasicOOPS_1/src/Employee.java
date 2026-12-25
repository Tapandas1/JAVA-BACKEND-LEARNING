// ABSTRACTION
// Abstract class means we cannot directly create an Employee object.
// It provides common properties and behavior for all employees.
public abstract class Employee {

    // ENCAPSULATION
    // Fields are private so they cannot be directly accessed
    // from outside this class.
    private int id;
    private String name;
    private double salary;

    // CONSTRUCTOR
    // Used to initialize an Employee object.
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // ENCAPSULATION
    // Getter allows controlled access to private data.
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // Setter allows us to control how salary is changed.
    public void setSalary(double salary) {

        // Business rule:
        // Salary cannot be negative.
        if (salary >= 0) {
            this.salary = salary;
        }
    }

    // Normal method
    public void displayEmployee() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    // ABSTRACTION
    // We know every employee should have a role,
    // but the implementation can be different.
    public abstract void work();
}