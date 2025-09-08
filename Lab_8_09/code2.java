import java.sql.*;
import java.nio.file.*;  // for reading sql_query.txt
import java.io.IOException;

public class code2 {
    public static void main(String[] args) throws Exception {
        // Load PostgreSQL driver
        Class.forName("org.postgresql.Driver");

        // Connect to DB
        Connection connection = DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/academic_system",
            "postgres",
            "7979028043" // <-- replace with your password
        );

        // Read queries from file
        String fileContent = readQueryFromFile("sql_query.txt");
        if (fileContent == null || fileContent.trim().isEmpty()) {
            System.out.println("sql_query.txt is empty or not found.");
            connection.close();
            return;
        }

        // Split queries by semicolon (;) - basic approach
        String[] queries = fileContent.split("(?i);"); // case-insensitive

        for (String query : queries) {
            query = query.trim();
            if (query.isEmpty()) continue; // skip empty queries

            System.out.println("\nExecuting Query:\n" + query);

            try (Statement stmt = connection.createStatement()) {
                boolean hasResultSet = stmt.execute(query);

                if (hasResultSet) {
                    ResultSet rs = stmt.getResultSet();
                    ResultSetMetaData rsmd = rs.getMetaData();
                    int columnCount = rsmd.getColumnCount();

                    // Print column headers
                    for (int i = 1; i <= columnCount; i++) {
                        System.out.printf("%-20s", rsmd.getColumnName(i));
                    }
                    System.out.println();

                    // Print rows
                    while (rs.next()) {
                        for (int i = 1; i <= columnCount; i++) {
                            System.out.printf("%-20s", rs.getString(i));
                        }
                        System.out.println();
                    }

                    rs.close();
                } else {
                    int updateCount = stmt.getUpdateCount();
                    System.out.println("Query OK, affected rows: " + updateCount);
                }

            } catch (SQLException e) {
                System.err.println("Error executing query: " + e.getMessage());
            }
        }

        // Cleanup
        connection.close();
    }

    // Helper function to read SQL query from file
    private static String readQueryFromFile(String filename) {
        try {
            return new String(Files.readAllBytes(Paths.get(filename)));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
