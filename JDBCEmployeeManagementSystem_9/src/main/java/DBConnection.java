import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Database URL
    private static final String URL =
            "jdbc:mysql://localhost:3306/employee_db";

    // MySQL username
    private static final String USERNAME =
            "root";

    // MySQL password
    private static final String PASSWORD =
            "12345";


    // Private constructor
    // We don't need to create objects of this class.
    private DBConnection() {
    }


    // Method responsible for creating database connection
    public static Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(
                URL,
                USERNAME,
                PASSWORD
        );
    }
}