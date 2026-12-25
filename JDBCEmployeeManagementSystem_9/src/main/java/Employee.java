public class Employee {

    private int id;

    private String name;

    private String email;

    private double salary;

    private String department;


    // Constructor for creating a new employee
    public Employee(
            String name,
            String email,
            double salary,
            String department
    ) {

        this.name = name;
        this.email = email;
        this.salary = salary;
        this.department = department;
    }


    // Constructor when ID already exists
    public Employee(
            int id,
            String name,
            String email,
            double salary,
            String department
    ) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.salary = salary;
        this.department = department;
    }


    // Getters

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }


    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setDepartment(String department) {
        this.department = department;
    }


    @Override
    public String toString() {

        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
}