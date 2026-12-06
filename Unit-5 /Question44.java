
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Question44 {
    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
        String user = "SYSTEM";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            Statement stmt = con.createStatement();

            String sql = "INSERT INTO STUDENT VALUES (1, 'Hetvi', 85)";

            int result = stmt.executeUpdate(sql);

            if (result > 0) {
                System.out.println("Record inserted successfully.");
            }

            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
