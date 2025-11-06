import java.sql.*;
import java.util.List;
import java.util.Scanner;

public class StudentView {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/yourDB", "root", "yourPassword");
            StudentController controller = new StudentController(con);

            while(true) {
                System.out.println("1. Add 2. View 3. Update 4. Delete 5. Exit");
                int choice = sc.nextInt();
                sc.nextLine();
                switch(choice) {
                    case 1:
                        System.out.print("StudentID: "); int id = sc.nextInt(); sc.nextLine();
                        System.out.print("Name: "); String name = sc.nextLine();
                        System.out.print("Department: "); String dept = sc.nextLine();
                        System.out.print("Marks: "); double marks = sc.nextDouble();
                        controller.addStudent(new Student(id, name, dept, marks));
                        System.out.println("Student added!");
                        break;
                    case 2:
                        List<Student> students = controller.getAllStudents();
                        for(Student s : students) {
                            System.out.println(s.getStudentID() + "\t" +
                                               s.getName() + "\t" +
                                               s.getDepartment() + "\t" +
                                               s.getMarks());
                        }
                        break;
                    case 3:
                        System.out.print("StudentID to update: "); int upid = sc.nextInt(); sc.nextLine();
                        System.out.print("New Name: "); String upname = sc.nextLine();
                        System.out.print("New Department: "); String updept = sc.nextLine();
                        System.out.print("New Marks: "); double upmarks = sc.nextDouble();
                        controller.updateStudent(new Student(upid, upname, updept, upmarks));
                        System.out.println("Student updated!");
                        break;
                    case 4:
                        System.out.print("StudentID to delete: "); int delid = sc.nextInt();
                        controller.deleteStudent(delid);
                        System.out.println("Student deleted!");
                        break;
                    case 5:
                        con.close();
                        System.out.println("Exiting...");
                        System.exit(0);
                }
            }

        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
