import dao.*;
import model.Student;
import java.util.Scanner;
import java.sql.Date;
import java.sql.Connection;
import db.DBConnection;
import java.sql.PreparedStatement;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        CourseDAO courseDAO = new CourseDAO();
        MarkDAO markDAO = new MarkDAO();

        while(true){

            System.out.println("\n===== MENU =====");
            System.out.println("a. Add Student");
            System.out.println("b. View Students");
            System.out.println("c. Update Student");
            System.out.println("d. Delete Student");
            System.out.println("e. Add Course");
            System.out.println("f. Get All Courses");
            System.out.println("g. View Course");
            System.out.println("h. Update Course");
            System.out.println("i. Delete Course");
            System.out.println("j. Add Mark");
            System.out.println("k. View Student Marks");
            System.out.println("l. Update Student Mark");
            System.out.println("m. Delete Student Mark");
            System.out.println("n. Exit");

            System.out.print("Choose option: ");
            char choice = sc.next().charAt(0);
            sc.nextLine(); // consume leftover newline

            switch(choice){

                case 'a':
                    System.out.print("First Name: ");
                    String firstName = sc.nextLine();

                    System.out.print("Last Name: ");
                    String lastName = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Date of Birth (yyyy-mm-dd): ");
                    String dob = sc.nextLine();

                    Date dateOfBirth = Date.valueOf(dob);

                    Student student = new Student(firstName, lastName, email, dateOfBirth);
                    studentDAO.addStudent(student);
                    break;

                case 'b':
                    studentDAO.getAllStudents();
                    break;

                case 'c':
                    System.out.print("Student ID to update: ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New First Name: ");
                    String fn = sc.nextLine();

                    System.out.print("New Last Name: ");
                    String ln = sc.nextLine();

                    System.out.print("New Email: ");
                    String em = sc.nextLine();

                    System.out.print("New Date of Birth (yyyy-mm-dd): ");
                    String dob2 = sc.nextLine();
                    Date db = Date.valueOf(dob2);

                    try (Connection conn = DBConnection.getConnection();
                         PreparedStatement ps = conn.prepareStatement(
                                 "UPDATE students SET first_name=?, last_name=?, email=?, date_of_birth=? WHERE id=?"
                         )) {

                        ps.setString(1, fn);
                        ps.setString(2, ln);
                        ps.setString(3, em);
                        ps.setDate(4, db);
                        ps.setInt(5, sid);

                        int rows = ps.executeUpdate();
                        if(rows > 0) System.out.println("Student Updated Successfully");
                        else System.out.println("Student ID not found");

                    } catch(Exception e) {
                        e.printStackTrace();
                    }
                    break;

                case 'd':
                    System.out.print("Student ID: ");
                    int dsid = sc.nextInt();
                    studentDAO.deleteStudent(dsid);
                    break;

                case 'e':
                    System.out.print("Course Name: ");
                    String cname = sc.nextLine();

                    System.out.print("Description: ");
                    String cdesc = sc.nextLine();

                    courseDAO.addCourse(cname, cdesc);
                    break;

                case 'f':
                    courseDAO.getAllCourses();
                    break;

                case 'g':
                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();
                    courseDAO.getCourseById(cid);
                    break;

                case 'h':
                    System.out.print("Course ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String n = sc.nextLine();

                    System.out.print("New Description: ");
                    String d = sc.nextLine();

                    courseDAO.updateCourse(uid, n, d);
                    break;

                case 'i':
                    System.out.print("Course ID: ");
                    int did = sc.nextInt();
                    courseDAO.deleteCourse(did);
                    break;

                case 'j':
                    System.out.print("Student ID: ");
                    int stid = sc.nextInt();

                    System.out.print("Course ID: ");
                    int coid = sc.nextInt();

                    System.out.print("Marks: ");
                    float m = sc.nextFloat();

                    markDAO.addMark(stid, coid, m);
                    break;

                case 'k':
                    System.out.print("Student ID: ");
                    int vid = sc.nextInt();
                    markDAO.viewStudentMarks(vid);
                    break;

                case 'l':
                    System.out.print("Student ID: ");
                    int usid = sc.nextInt();

                    System.out.print("Course ID: ");
                    int ucid = sc.nextInt();

                    System.out.print("New Marks: ");
                    float nm = sc.nextFloat();

                    markDAO.updateMark(usid, ucid, nm);
                    break;

                case 'm':
                    System.out.print("Student ID: ");
                    int ds = sc.nextInt();

                    System.out.print("Course ID: ");
                    int dc = sc.nextInt();

                    markDAO.deleteMark(ds, dc);
                    break;

                case 'n':
                    System.out.println("Exiting program...");
                    System.exit(0);

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}