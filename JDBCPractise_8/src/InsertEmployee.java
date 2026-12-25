import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertEmployee {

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

        /*
        ? = placeholder

        We will provide the actual values later.
        */

        String sql =
                "INSERT INTO employees " +
                        "(name, email, salary, department) " +
                        "VALUES (?, ?, ?, ?)";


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
            // PROVIDE VALUES
            // =================================================

            statement.setString(
                    1,
                    "Kunal"
            );

            statement.setString(
                    2,
                    "kunal@gmail.com"
            );

            statement.setDouble(
                    3,
                    55000
            );

            statement.setString(
                    4,
                    "IT"
            );


            // =================================================
            // EXECUTE INSERT
            // =================================================

            int rows =
                    statement.executeUpdate();


            System.out.println(
                    rows + " employee inserted!"
            );


            // =================================================
            // CLOSE RESOURCES
            // =================================================

            statement.close();

            connection.close();


        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}