import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentController {
    private Connection con;
    public StudentController(Connection con) {
        this.con = con;
    }

    public void addStudent(Student s) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO Student(StudentID, Name, Department, Marks) VALUES(?,?,?,?)");
        ps.setInt(1, s.getStudentID());
        ps.setString(2, s.getName());
        ps.setString(3, s.getDepartment());
        ps.setDouble(4, s.getMarks());
        ps.executeUpdate();
    }

    public List<Student> getAllStudents() throws SQLException {
        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM Student");
        List<Student> list = new ArrayList<>();
        while(rs.next()) {
            list.add(new Student(
                rs.getInt("StudentID"),
                rs.getString("Name"),
                rs.getString("Department"),
                rs.getDouble("Marks")
            ));
        }
        return list;
    }

    public void updateStudent(Student s) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
            "UPDATE Student SET Name=?, Department=?, Marks=? WHERE StudentID=?");
        ps.setString(1, s.getName());
        ps.setString(2, s.getDepartment());
        ps.setDouble(3, s.getMarks());
        ps.setInt(4, s.getStudentID());
        ps.executeUpdate();
    }

    public void deleteStudent(int studentID) throws SQLException {
        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM Student WHERE StudentID=?");
        ps.setInt(1, studentID);
        ps.executeUpdate();
    }
}
