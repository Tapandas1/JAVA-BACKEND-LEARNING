import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SelectEmployee {

    public static void main(String[] args) {

        // =====================================================
        // DATABASE DETAILS
        // =====================================================

        String url =
                "jdbc:mysql://localhost:3306/employee_db";

        String username = "root";

        String password = "12345";


        // =====================================================
        // SQL QUERY
        // =====================================================

        String sql =
                "SELECT * FROM employees";


        try {

            // =================================================
            // CREATE CONNECTION
            // =================================================

            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );


            // =================================================
            // CREATE PREPARED STATEMENT
            // =================================================

            PreparedStatement statement =
                    connection.prepareStatement(sql);


            // =================================================
            // EXECUTE SELECT
            // =================================================

            ResultSet result =
                    statement.executeQuery();


            // =================================================
            // READ RESULT
            // =================================================

            while (result.next()) {

                int id =
                        result.getInt("id");

                String name =
                        result.getString("name");

                String email =
                        result.getString("email");

                double salary =
                        result.getDouble("salary");

                String department =
                        result.getString("department");


                System.out.println(
                        "ID: " + id
                );

                System.out.println(
                        "Name: " + name
                );

                System.out.println(
                        "Email: " + email
                );

                System.out.println(
                        "Salary: " + salary
                );

                System.out.println(
                        "Department: " + department
                );

                System.out.println(
                        "-----------------------"
                );
            }


            // =================================================
            // CLOSE RESOURCES
            // =================================================

            result.close();

            statement.close();

            connection.close();


        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}