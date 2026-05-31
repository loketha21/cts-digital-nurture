
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class TransactionHandlingDemo {
    private static final String DB_URL = "jdbc:sqlite:bank.db";

    public static void transferFunds(int sourceId, int targetId, double amount) {
        String debitQuery = "UPDATE accounts SET balance = balance - ? WHERE id = ?";
        String creditQuery = "UPDATE accounts SET balance = balance + ? WHERE id = ?";

        Connection conn = null;
        try {
            conn = DriverManager.getConnection(DB_URL);
            conn.setAutoCommit(false); // Begin transaction manual state

            try (PreparedStatement debitStmt = conn.prepareStatement(debitQuery);
                 PreparedStatement creditStmt = conn.prepareStatement(creditQuery)) {
                
                // Process Debit
                debitStmt.setDouble(1, amount);
                debitStmt.setInt(2, sourceId);
                debitStmt.executeUpdate();

                // Process Credit
                creditStmt.setDouble(1, amount);
                creditStmt.setInt(2, targetId);
                creditStmt.executeUpdate();

                conn.commit(); // Save states safely
                System.out.println("Transaction finalized and committed successfully.");
            } catch (Exception executionError) {
                if (conn != null) {
                    System.out.println("Execution step failed. Triggering rollback protection reset.");
                    conn.rollback();
                }
                throw executionError;
            }
        } catch (Exception globalException) {
            System.err.println("Critical System Alert: " + globalException.getMessage());
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (Exception cse) { cse.printStackTrace(); }
        }
    }

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS accounts (id INTEGER PRIMARY KEY, balance REAL);");
            stmt.execute("INSERT OR IGNORE INTO accounts (id, balance) VALUES (1, 1000.00), (2, 500.00);");
        } catch (Exception ignored) {}

        transferFunds(1, 2, 250.0);
    }
}