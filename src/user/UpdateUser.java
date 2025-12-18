package user;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateUser {

    public static void update(String username, String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE users SET email=?, password=? WHERE username=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);
            ps.setString(3, username);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ User updated successfully");
            } else {
                System.out.println("❌ User not found");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
