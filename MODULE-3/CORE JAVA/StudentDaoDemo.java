
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

class StudentDAO {
    private final String url = "jdbc:sqlite:sample.db";

    public void insertStudent(int id, String name) {
        String query = "INSERT OR IGNORE INTO students (id, name) VALUES (?, ?)";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            pstmt.setString(2, name);
            pstmt.executeUpdate();
            System.out.println("Student record added successfully.");
        } catch (Exception e) {
            System.out.println("Insertion Failure: " + e.getMessage());
        }
    }

    public void updateStudentName(int id, String newName) {
        String query = "UPDATE students SET name = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, newName);
            pstmt.setInt(2, id);
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Update complete. Rows modified: " + rowsAffected);
        } catch (Exception e) {
            System.out.println("Update Failure: " + e.getMessage());
        }
    }
}

public class StudentDaoDemo {
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:sample.db");
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS students (id INTEGER PRIMARY KEY, name TEXT);");
        } catch (Exception ignored) {}

        StudentDAO dao = new StudentDAO();
        dao.insertStudent(201, "Alice");
        dao.updateStudentName(201, "Alice Smith");
    }
}