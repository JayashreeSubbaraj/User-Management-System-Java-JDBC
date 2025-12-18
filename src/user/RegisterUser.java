package user;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterUser {

    public static void register(String username, String email, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO users(username, email, password) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, password);

            ps.executeUpdate();
            System.out.println("✅ User registered successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
