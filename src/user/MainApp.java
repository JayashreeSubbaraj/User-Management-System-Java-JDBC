package user;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

       
        CreateTable.createUsersTable();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n====== USER MANAGEMENT SYSTEM ======");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. View Users");
            System.out.println("4. Update User");
            System.out.println("5. Delete User");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Username: ");
                    String u = sc.next();
                    System.out.print("Email: ");
                    String e = sc.next();
                    System.out.print("Password: ");
                    String p = sc.next();
                    RegisterUser.register(u, e, p);
                    break;

                case 2:
                    System.out.print("Username: ");
                    u = sc.next();
                    System.out.print("Password: ");
                    p = sc.next();
                    LoginUser.login(u, p);
                    break;

                case 3:
                    ViewUser.viewAll();
                    break;

                case 4:
                    System.out.print("Username: ");
                    u = sc.next();
                    System.out.print("New Email: ");
                    e = sc.next();
                    System.out.print("New Password: ");
                    p = sc.next();
                    UpdateUser.update(u, e, p);
                    break;

                case 5:
                    System.out.print("Username: ");
                    u = sc.next();
                    System.out.print("Password: ");
                    p = sc.next();
                    DeleteUser.delete(u, p);
                    break;

                case 6:
                    System.out.println("🙏 Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice");
            }
        }
    }
}
