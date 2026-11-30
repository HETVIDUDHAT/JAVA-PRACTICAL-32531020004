import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCStudentRecord {

    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "root";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sql = "INSERT INTO Student (grno, name, marks) VALUES (?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            PreparedStatement pst = con.prepareStatement(sql);

            System.out.print("Enter GR No: ");
            int grno = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            pst.setInt(1, grno);
            pst.setString(2, name);
            pst.setInt(3, marks);

            int rows = pst.executeUpdate();

            System.out.println(rows + " row(s) inserted.");

            pst.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());

        } finally {
            sc.close();
        }
    }
}
