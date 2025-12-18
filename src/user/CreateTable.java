package user;

import java.sql.Connection;
import java.sql.Statement;

public class CreateTable {

    public static void createUsersTable() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS users ("
                       + "id INT AUTO_INCREMENT PRIMARY KEY,"
                       + "username VARCHAR(50) UNIQUE NOT NULL,"
                       + "email VARCHAR(100) UNIQUE NOT NULL,"
                       + "password VARCHAR(100) NOT NULL"
                       + ")";

            st.executeUpdate(sql);
            System.out.println(" Users table ready");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
