
// Part A - MySQL JDBC Fetch
import java.sql.*;

public class PartA {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "password";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT EmpID, Name, Salary FROM Employee");

            System.out.println("Employee Data:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("EmpID") +
                                   ", Name: " + rs.getString("Name") +
                                   ", Salary: " + rs.getDouble("Salary"));
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
