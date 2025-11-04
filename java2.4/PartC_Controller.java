
import java.sql.*;

public class PartC_Controller {
    String url = "jdbc:mysql://localhost:3306/testdb";
    String user = "root";
    String password = "password";

    public Connection connect() throws Exception {
        return DriverManager.getConnection(url, user, password);
    }

    public void addStudent(PartC_Model s) throws Exception {
        Connection con = connect();
        PreparedStatement ps = con.prepareStatement("INSERT INTO Student VALUES (?, ?, ?, ?)");
        ps.setInt(1, s.getStudentID());
        ps.setString(2, s.getName());
        ps.setString(3, s.getDepartment());
        ps.setDouble(4, s.getMarks());
        ps.executeUpdate();
        con.close();
    }

    public void viewStudents() throws Exception {
        Connection con = connect();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM Student");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                               " " + rs.getString(3) + " " + rs.getDouble(4));
        }
        con.close();
    }
}
