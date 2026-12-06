
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Question46 {
    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
        String user = "SYSTEM";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            Statement stmt = con.createStatement();

            String sql = "UPDATE STUDENT SET MARKS = 95 WHERE ID = 1";

            int result = stmt.executeUpdate(sql);

            if (result > 0) {
                System.out.println("Record updated successfully.");
            } else {
                System.out.println("Record not found.");
            }

            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
