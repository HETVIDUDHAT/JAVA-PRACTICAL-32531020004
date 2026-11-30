import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCCrudApplication {

    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "root";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    static void insertStudent(Scanner sc) {
        String sql = "INSERT INTO Student (grno, name, marks) VALUES (?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            System.out.print("Enter GR No: ");
            int grno = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            pst.setInt(1, grno);
            pst.setString(2, name);
            pst.setInt(3, marks);

            int rows = pst.executeUpdate();

            System.out.println(rows + " row(s) inserted.");

        } catch (SQLException e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

    static void displayStudents() {
        String sql = "SELECT * FROM Student";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            System.out.println("\n----- Student Records -----");

            while (rs.next()) {
                System.out.println(
                        "GR No: " + rs.getInt("grno")
                        + ", Name: " + rs.getString("name")
                        + ", Marks: " + rs.getInt("marks")
                );
            }

        } catch (SQLException e) {
            System.out.println("Display Error: " + e.getMessage());
        }
    }

    static void updateStudent(Scanner sc) {
        String sql = "UPDATE Student SET name = ?, marks = ? WHERE grno = ?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            System.out.print("Enter GR No to update: ");
            int grno = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Marks: ");
            int marks = sc.nextInt();

            pst.setString(1, name);
            pst.setInt(2, marks);
            pst.setInt(3, grno);

            int rows = pst.executeUpdate();

            System.out.println(rows + " row(s) updated.");

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    static void deleteStudent(Scanner sc) {
        String sql = "DELETE FROM Student WHERE grno = ?";

        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            System.out.print("Enter GR No to delete: ");
            int grno = sc.nextInt();

            pst.setInt(1, grno);

            int rows = pst.executeUpdate();

            System.out.println(rows + " row(s) deleted.");

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            sc.close();
            return;
        }

        int choice;

        do {
            System.out.println("\n===== JDBC CRUD APPLICATION =====");
            System.out.println("1. Insert Student");
            System.out.println("2. Display Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insertStudent(sc);
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    updateStudent(sc);
                    break;

                case 4:
                    deleteStudent(sc);
                    break;

                case 5:
                    System.out.println("Program exited.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
