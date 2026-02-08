import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/iam";
        String user = "root";
        String password = "Ssvv18**";

        return DriverManager.getConnection(url, user, password);
    }
}