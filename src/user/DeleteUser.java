package user;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteUser {

    public static void delete(String username, String password) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Account deleted successfully");
            } else {
                System.out.println("❌ Invalid username or password");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
