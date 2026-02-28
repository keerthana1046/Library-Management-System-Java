import java.sql.Connection;
import java.sql.DriverManager;


public class DatabaseConnection {
    private static final String URL="jdbc:mysql://localhost:3306/library_db";
    private static final String USER="root";
    private static final String PASSWORD="keerthana@10";

    public static Connection getConnection() throws Exception{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
