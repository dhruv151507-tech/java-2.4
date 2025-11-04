
// Part B - CRUD with JDBC
import java.sql.*;
import java.util.Scanner;

public class PartB {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "password";

        try (Connection con = DriverManager.getConnection(url, user, password)) {
            Scanner sc = new Scanner(System.in);
            con.setAutoCommit(false);

            while (true) {
                System.out.println("\n1. Insert Product\n2. View Products\n3. Update Product\n4. Delete Product\n5. Exit");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        PreparedStatement insert = con.prepareStatement("INSERT INTO Product VALUES (?, ?, ?, ?)");
                        System.out.print("Enter ProductID: ");
                        insert.setInt(1, sc.nextInt());
                        System.out.print("Enter Name: ");
                        insert.setString(2, sc.next());
                        System.out.print("Enter Price: ");
                        insert.setDouble(3, sc.nextDouble());
                        System.out.print("Enter Quantity: ");
                        insert.setInt(4, sc.nextInt());
                        insert.executeUpdate();
                        con.commit();
                        break;

                    case 2:
                        Statement stmt = con.createStatement();
                        ResultSet rs = stmt.executeQuery("SELECT * FROM Product");
                        while (rs.next()) {
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                                               " " + rs.getDouble(3) + " " + rs.getInt(4));
                        }
                        break;

                    case 3:
                        PreparedStatement update = con.prepareStatement("UPDATE Product SET Price=?, Quantity=? WHERE ProductID=?");
                        System.out.print("Enter ProductID: ");
                        update.setInt(3, sc.nextInt());
                        System.out.print("Enter New Price: ");
                        update.setDouble(1, sc.nextDouble());
                        System.out.print("Enter New Quantity: ");
                        update.setInt(2, sc.nextInt());
                        update.executeUpdate();
                        con.commit();
                        break;

                    case 4:
                        PreparedStatement delete = con.prepareStatement("DELETE FROM Product WHERE ProductID=?");
                        System.out.print("Enter ProductID: ");
                        delete.setInt(1, sc.nextInt());
                        delete.executeUpdate();
                        con.commit();
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
