import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {
        Class.forName("org.postgresql.Driver"); // 👈 ВАЖНО

        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/Online_Banking_Application",
                "postgres",
                "malware00@"
        );
    }
}
