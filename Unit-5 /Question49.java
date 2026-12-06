
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Question49 {
    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
        String user = "SYSTEM";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            String sql = "SELECT * FROM STUDENT WHERE ID = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, 2);

            ResultSet rs = ps.executeQuery();

            System.out.println("ID\tNAME\tMARKS");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("ID") + "\t" +
                    rs.getString("NAME") + "\t" +
                    rs.getInt("MARKS")
                );
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
