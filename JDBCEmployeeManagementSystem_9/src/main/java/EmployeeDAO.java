import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {


    // =====================================================
    // CREATE / INSERT
    // =====================================================

    public void addEmployee(Employee employee) {

        String sql =
                "INSERT INTO employees " +
                        "(name, email, salary, department) " +
                        "VALUES (?, ?, ?, ?)";


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(
                    1,
                    employee.getName()
            );

            statement.setString(
                    2,
                    employee.getEmail()
            );

            statement.setDouble(
                    3,
                    employee.getSalary()
            );

            statement.setString(
                    4,
                    employee.getDepartment()
            );


            int rows =
                    statement.executeUpdate();


            if (rows > 0) {

                System.out.println(
                        "\nEmployee added successfully!"
                );

            }


        } catch (SQLException e) {

            System.out.println(
                    "\nError adding employee: "
                            + e.getMessage()
            );
        }
    }


    // =====================================================
    // READ ALL
    // =====================================================

    public List<Employee> getAllEmployees() {

        List<Employee> employees =
                new ArrayList<>();


        String sql =
                "SELECT * FROM employees";


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql);

                ResultSet result =
                        statement.executeQuery()
        ) {


            while (result.next()) {

                Employee employee =
                        new Employee(

                                result.getInt("id"),

                                result.getString("name"),

                                result.getString("email"),

                                result.getDouble("salary"),

                                result.getString("department")
                        );


                employees.add(employee);
            }


        } catch (SQLException e) {

            System.out.println(
                    "\nError fetching employees: "
                            + e.getMessage()
            );
        }


        return employees;
    }


    // =====================================================
    // READ BY ID
    // =====================================================

    public Employee getEmployeeById(int id) {

        String sql =
                "SELECT * FROM employees " +
                        "WHERE id = ?";


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(
                    1,
                    id
            );


            try (
                    ResultSet result =
                            statement.executeQuery()
            ) {

                if (result.next()) {

                    return new Employee(

                            result.getInt("id"),

                            result.getString("name"),

                            result.getString("email"),

                            result.getDouble("salary"),

                            result.getString("department")
                    );
                }
            }


        } catch (SQLException e) {

            System.out.println(
                    "\nError finding employee: "
                            + e.getMessage()
            );
        }


        return null;
    }


    // =====================================================
    // UPDATE
    // =====================================================

    public void updateEmployee(Employee employee) {

        String sql =
                "UPDATE employees " +
                        "SET name = ?, " +
                        "email = ?, " +
                        "salary = ?, " +
                        "department = ? " +
                        "WHERE id = ?";


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {


            statement.setString(
                    1,
                    employee.getName()
            );

            statement.setString(
                    2,
                    employee.getEmail()
            );

            statement.setDouble(
                    3,
                    employee.getSalary()
            );

            statement.setString(
                    4,
                    employee.getDepartment()
            );

            statement.setInt(
                    5,
                    employee.getId()
            );


            int rows =
                    statement.executeUpdate();


            if (rows > 0) {

                System.out.println(
                        "\nEmployee updated successfully!"
                );

            } else {

                System.out.println(
                        "\nEmployee not found!"
                );
            }


        } catch (SQLException e) {

            System.out.println(
                    "\nError updating employee: "
                            + e.getMessage()
            );
        }
    }


    // =====================================================
    // DELETE
    // =====================================================

    public void deleteEmployee(int id) {

        String sql =
                "DELETE FROM employees " +
                        "WHERE id = ?";


        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {


            statement.setInt(
                    1,
                    id
            );


            int rows =
                    statement.executeUpdate();


            if (rows > 0) {

                System.out.println(
                        "\nEmployee deleted successfully!"
                );

            } else {

                System.out.println(
                        "\nEmployee not found!"
                );
            }


        } catch (SQLException e) {

            System.out.println(
                    "\nError deleting employee: "
                            + e.getMessage()
            );
        }
    }
}