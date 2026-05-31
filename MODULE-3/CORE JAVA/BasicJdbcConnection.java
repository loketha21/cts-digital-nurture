
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class BasicJdbcConnection {
    public static void main(String[] args) {
        
        String connectionUrl = "jdbc:sqlite:sample.db"; 

        try {
           
            Class.forName("org.sqlite.JDBC");
            
            try (Connection conn = DriverManager.getConnection(connectionUrl);
                 Statement stmt = conn.createStatement()) {
                
                System.out.println("Connection established to standard interface database.");
                
                
                stmt.execute("CREATE TABLE IF NOT EXISTS students (id INTEGER PRIMARY KEY, name TEXT);");
                stmt.execute("INSERT OR IGNORE INTO students (id, name) VALUES (1, 'Lok');");

                String sqlQuery = "SELECT id, name FROM students";
                try (ResultSet rs = stmt.executeQuery(sqlQuery)) {
                    while (rs.next()) {
                        System.out.println("ID: " + rs.getInt("id") + "\tName: " + rs.getString("name"));
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Database Exception Encountered: " + e.getMessage());
        }
    }
}