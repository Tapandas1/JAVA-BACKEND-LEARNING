import java.sql.Connection;
import java.sql.DriverManager;

public class Main {

    public static void main(String[] args) {

        // MySQL database URL
        String url =
                "jdbc:mysql://localhost:3306/employee_db";

        // MySQL username
        String username = "root";

        // MySQL password
        String password = "12345";


        try {

            // Create connection between Java and MySQL
            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );


            System.out.println(
                    "Database connected successfully!"
            );


            // Close connection
            connection.close();


        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}