package DBUtils;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 * DBConnection 
 * Establishes a connection to the MySQL database
 *  for the Cardiac Records application.
 * ITS 340
 * @author jamesnoble
 */
public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/Cardiac_Records?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "wosfoS-fupfij"; // Change to your db password

    public static Connection getConnection() throws Exception {

        // Load MySQL Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Return connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
