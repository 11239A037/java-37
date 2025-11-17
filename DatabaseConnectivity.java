    import java.sql.*;

    public class DatabaseConnectivity {
        public static void main(String[] args) {
            try {
                // Load the SQLite JDBC driver
                Class.forName("org.sqlite.JDBC");

                // Connect to the database
                Connection connection = DriverManager.getConnection("jdbc:sqlite:sample.db");

                // Create a statement
                Statement statement = connection.createStatement();

                // Execute a query (assuming a table 'employees' exists)
                ResultSet resultSet = statement.executeQuery("SELECT * FROM employees");

                // Process the result set
                while (resultSet.next()) {
                    System.out.println("ID: " + resultSet.getInt("id"));
                    System.out.println("Name: " + resultSet.getString("name"));
                }

                // Close resources
                resultSet.close();
                statement.close();
                connection.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
