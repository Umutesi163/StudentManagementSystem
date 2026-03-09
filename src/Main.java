import dao.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        StudentDAO studentDAO=new StudentDAO();
        CourseDAO courseDAO=new CourseDAO();
        MarkDAO markDAO=new MarkDAO();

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

            char choice=sc.next().charAt(0);

            switch(choice){

                case 'e':
                    sc.nextLine();
                    System.out.print("Course Name: ");
                    String name=sc.nextLine();

                    System.out.print("Description: ");
                    String desc=sc.nextLine();

                    courseDAO.addCourse(name,desc);
                    break;

                case 'f':
                    courseDAO.getAllCourses();
                    break;

                case 'g':
                    System.out.print("Course ID: ");
                    int cid=sc.nextInt();
                    courseDAO.getCourseById(cid);
                    break;

                case 'h':
                    System.out.print("Course ID: ");
                    int uid=sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String n=sc.nextLine();

                    System.out.print("New Description: ");
                    String d=sc.nextLine();

                    courseDAO.updateCourse(uid,n,d);
                    break;

                case 'i':
                    System.out.print("Course ID: ");
                    int did=sc.nextInt();
                    courseDAO.deleteCourse(did);
                    break;

                case 'j':
                    System.out.print("Student ID: ");
                    int sid=sc.nextInt();

                    System.out.print("Course ID: ");
                    int coid=sc.nextInt();

                    System.out.print("Marks: ");
                    float m=sc.nextFloat();

                    markDAO.addMark(sid,coid,m);
                    break;

                case 'k':
                    System.out.print("Student ID: ");
                    int vid=sc.nextInt();
                    markDAO.viewStudentMarks(vid);
                    break;

                case 'l':
                    System.out.print("Student ID: ");
                    int usid=sc.nextInt();

                    System.out.print("Course ID: ");
                    int ucid=sc.nextInt();

                    System.out.print("New Marks: ");
                    float nm=sc.nextFloat();

                    markDAO.updateMark(usid,ucid,nm);
                    break;

                case 'm':
                    System.out.print("Student ID: ");
                    int dsid=sc.nextInt();

                    System.out.print("Course ID: ");
                    int dcid=sc.nextInt();

                    markDAO.deleteMark(dsid,dcid);
                    break;

                case 'n':
                    System.exit(0);
            }
        }
    }
}