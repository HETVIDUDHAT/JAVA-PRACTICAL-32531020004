
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Question48 {
    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
        String user = "SYSTEM";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            String sql = "INSERT INTO STUDENT (ID, NAME, MARKS) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 2);
            ps.setString(2, "Hetvi");
            ps.setInt(3, 90);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Record inserted successfully using PreparedStatement.");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
