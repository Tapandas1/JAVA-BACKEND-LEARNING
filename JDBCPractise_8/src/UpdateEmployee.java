import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateEmployee {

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
                "UPDATE employees " +
                        "SET salary = ? " +
                        "WHERE id = ?";


        try {

            // Create database connection
            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );


            // Create PreparedStatement
            PreparedStatement statement =
                    connection.prepareStatement(sql);


            // =================================================
            // SET VALUES
            // =================================================

            // First ? → new salary
            statement.setDouble(
                    1,
                    50000
            );

            // Second ? → employee ID
            statement.setInt(
                    2,
                    1
            );


            // =================================================
            // EXECUTE UPDATE
            // =================================================

            int rows =
                    statement.executeUpdate();


            System.out.println(
                    rows + " employee updated!"
            );


            // Close resources
            statement.close();

            connection.close();


        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}