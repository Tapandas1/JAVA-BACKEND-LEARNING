import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SelectWithParameter {

    public static void main(String[] args) {

        String url =
                "jdbc:mysql://localhost:3306/employee_db";

        String username = "root";

        String password = "12345";


        String sql =
                "SELECT * FROM employees " +
                        "WHERE department = ?";


        try {

            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );


            PreparedStatement statement =
                    connection.prepareStatement(sql);


            // Set the ? value
            statement.setString(
                    1,
                    "IT"
            );


            // Execute SELECT
            ResultSet result =
                    statement.executeQuery();


            // Read rows
            while (result.next()) {

                int id =
                        result.getInt("id");

                String name =
                        result.getString("name");

                double salary =
                        result.getDouble("salary");


                System.out.println(
                        id + " | "
                                + name + " | "
                                + salary
                );
            }


            result.close();

            statement.close();

            connection.close();


        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}