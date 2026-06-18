import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    public void addStudent(int id, String name, String course) {

        try {
            Connection con = DatabaseConnection.getConnection();

            String query = "INSERT INTO students VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, course);

            ps.executeUpdate();
            System.out.println("Student Added Successfully!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewStudents() {
        try {
            Connection con = DatabaseConnection.getConnection();

            String query = "SELECT * FROM students";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " "
                                + rs.getString("name") + " "
                                + rs.getString("course"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchStudent(int id) {
        try {
            Connection con = DatabaseConnection.getConnection();

            String query = "SELECT * FROM students WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("ID:" + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course:" + rs.getString("course"));

            } else {

                System.out.println("student Not Found!");

            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "DELETE FROM students WHERE id =?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("Student NOt Found!");
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}