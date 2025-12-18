package user;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewUser {

    public static void viewAll() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM users");

            System.out.println("\nID\tUSERNAME\tEMAIL");
            System.out.println("--------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("username") + "\t\t" +
                        rs.getString("email")
                );
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
