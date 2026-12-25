import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteEmployee {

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
                "DELETE FROM employees " +
                        "WHERE id = ?";


        try {

            // Create connection
            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );


            // Create PreparedStatement
            PreparedStatement statement =
                    connection.prepareStatement(sql);


            // Set employee ID
            statement.setInt(
                    1,
                    3
            );


            // Execute DELETE
            int rows =
                    statement.executeUpdate();


            System.out.println(
                    rows + " employee deleted!"
            );


            // Close resources
            statement.close();

            connection.close();


        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}