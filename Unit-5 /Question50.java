
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Question50 {
    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521/XEPDB1";
        String user = "SYSTEM";
        String password = "your_password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            // Update Record
            String updateSql = "UPDATE STUDENT SET MARKS = ? WHERE ID = ?";

            PreparedStatement ps1 = con.prepareStatement(updateSql);

            ps1.setInt(1, 95);
            ps1.setInt(2, 2);

            int updateResult = ps1.executeUpdate();

            if (updateResult > 0) {
                System.out.println("Record updated successfully.");
            } else {
                System.out.println("Record not found for update.");
            }

            ps1.close();

            // Delete Record
            String deleteSql = "DELETE FROM STUDENT WHERE ID = ?";

            PreparedStatement ps2 = con.prepareStatement(deleteSql);

            ps2.setInt(1, 2);

            int deleteResult = ps2.executeUpdate();

            if (deleteResult > 0) {
                System.out.println("Record deleted successfully.");
            } else {
                System.out.println("Record not found for deletion.");
            }

            ps2.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
