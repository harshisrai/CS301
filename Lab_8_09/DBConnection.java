import java.sql.*;

public class DBConnection {
    public static void main(String[] args) {
        Connection con = null;
        try {
            // 1. Load the PostgreSQL JDBC driver
            Class.forName("org.postgresql.Driver");

            // 2. Connect to database
            con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/academic_system",
                "postgres",
                "7979028043"
            );

            if (con != null) {
                System.out.println("Connected to database!");
            } else {
                System.out.println("Failed to connect!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
