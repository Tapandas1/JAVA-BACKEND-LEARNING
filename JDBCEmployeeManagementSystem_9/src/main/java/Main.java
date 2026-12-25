import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner =
                new Scanner(System.in);

        EmployeeDAO employeeDAO =
                new EmployeeDAO();


        // =================================================
        // APPLICATION LOOP
        // =================================================

        while (true) {

            System.out.println(
                    "\n================================"
            );

            System.out.println(
                    " Employee Management System"
            );

            System.out.println(
                    "================================"
            );

            System.out.println(
                    "1. Add Employee"
            );

            System.out.println(
                    "2. View All Employees"
            );

            System.out.println(
                    "3. Find Employee By ID"
            );

            System.out.println(
                    "4. Update Employee"
            );

            System.out.println(
                    "5. Delete Employee"
            );

            System.out.println(
                    "6. Exit"
            );

            System.out.print(
                    "\nEnter your choice: "
            );


            int choice =
                    scanner.nextInt();

            scanner.nextLine();


            // =================================================
            // MENU
            // =================================================

            switch (choice) {

                case 1:

                    addEmployee(
                            scanner,
                            employeeDAO
                    );

                    break;


                case 2:

                    viewAllEmployees(
                            employeeDAO
                    );

                    break;


                case 3:

                    findEmployee(
                            scanner,
                            employeeDAO
                    );

                    break;


                case 4:

                    updateEmployee(
                            scanner,
                            employeeDAO
                    );

                    break;


                case 5:

                    deleteEmployee(
                            scanner,
                            employeeDAO
                    );

                    break;


                case 6:

                    System.out.println(
                            "\nThank you! Goodbye."
                    );

                    scanner.close();

                    return;


                default:

                    System.out.println(
                            "\nInvalid choice!"
                    );
            }
        }
    }


    // =====================================================
    // ADD EMPLOYEE
    // =====================================================

    private static void addEmployee(
            Scanner scanner,
            EmployeeDAO employeeDAO
    ) {

        System.out.println(
                "\n--- Add Employee ---"
        );


        System.out.print(
                "Enter name: "
        );

        String name =
                scanner.nextLine();


        System.out.print(
                "Enter email: "
        );

        String email =
                scanner.nextLine();


        System.out.print(
                "Enter salary: "
        );

        double salary =
                scanner.nextDouble();

        scanner.nextLine();


        System.out.print(
                "Enter department: "
        );

        String department =
                scanner.nextLine();


        Employee employee =
                new Employee(
                        name,
                        email,
                        salary,
                        department
                );


        employeeDAO.addEmployee(
                employee
        );
    }


    // =====================================================
    // VIEW ALL EMPLOYEES
    // =====================================================

    private static void viewAllEmployees(
            EmployeeDAO employeeDAO
    ) {

        System.out.println(
                "\n--- All Employees ---"
        );


        List<Employee> employees =
                employeeDAO.getAllEmployees();


        if (employees.isEmpty()) {

            System.out.println(
                    "No employees found."
            );

            return;
        }


        for (Employee employee : employees) {

            System.out.println(
                    employee
            );
        }
    }


    // =====================================================
    // FIND EMPLOYEE
    // =====================================================

    private static void findEmployee(
            Scanner scanner,
            EmployeeDAO employeeDAO
    ) {

        System.out.println(
                "\n--- Find Employee ---"
        );


        System.out.print(
                "Enter employee ID: "
        );


        int id =
                scanner.nextInt();

        scanner.nextLine();


        Employee employee =
                employeeDAO.getEmployeeById(
                        id
                );


        if (employee == null) {

            System.out.println(
                    "Employee not found!"
            );

        } else {

            System.out.println(
                    "\nEmployee found:"
            );

            System.out.println(
                    employee
            );
        }
    }


    // =====================================================
    // UPDATE EMPLOYEE
    // =====================================================

    private static void updateEmployee(
            Scanner scanner,
            EmployeeDAO employeeDAO
    ) {

        System.out.println(
                "\n--- Update Employee ---"
        );


        System.out.print(
                "Enter employee ID: "
        );


        int id =
                scanner.nextInt();

        scanner.nextLine();


        // Check whether employee exists
        Employee existingEmployee =
                employeeDAO.getEmployeeById(
                        id
                );


        if (existingEmployee == null) {

            System.out.println(
                    "Employee not found!"
            );

            return;
        }


        System.out.print(
                "Enter new name: "
        );

        String name =
                scanner.nextLine();


        System.out.print(
                "Enter new email: "
        );

        String email =
                scanner.nextLine();


        System.out.print(
                "Enter new salary: "
        );

        double salary =
                scanner.nextDouble();

        scanner.nextLine();


        System.out.print(
                "Enter new department: "
        );

        String department =
                scanner.nextLine();


        Employee employee =
                new Employee(
                        id,
                        name,
                        email,
                        salary,
                        department
                );


        employeeDAO.updateEmployee(
                employee
        );
    }


    // =====================================================
    // DELETE EMPLOYEE
    // =====================================================

    private static void deleteEmployee(
            Scanner scanner,
            EmployeeDAO employeeDAO
    ) {

        System.out.println(
                "\n--- Delete Employee ---"
        );


        System.out.print(
                "Enter employee ID: "
        );


        int id =
                scanner.nextInt();

        scanner.nextLine();


        employeeDAO.deleteEmployee(
                id
        );
    }
}