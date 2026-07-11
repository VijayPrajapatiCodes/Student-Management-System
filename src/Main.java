import dao.StudentDAO;
import model.Student;
import service.StudentService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();
        Scanner sc = new Scanner(System.in);


        /*
        =====================================================
        OLD JDBC TESTING CODE
        =====================================================

        StudentDAO studentDAO = new StudentDAO();

        // VIEW ALL STUDENTS TEST
        // studentDAO.viewAllStudents();


        // SEARCH STUDENT TEST
        studentDAO.searchStudentById(100);


        // UPDATE STUDENT TEST
        Student updatedStudent = new Student(
                101,                    // Existing ID
                "Vijay Kumar Prajapati",
                23,
                "Male",
                "Java Backend Developer",
                "vijaynew@gmail.com",
                "9876543210",
                95.5
        );

        studentDAO.updateStudent(updatedStudent);


        // ADD STUDENT TEST

        Student student = new Student(
                101,
                "Vijay Prajapati",
                22,
                "Male",
                "Java Full Stack",
                "vijay@gmail.com",
                "9876543210",
                89.5
        );

        StudentDAO studentDAO = new StudentDAO();

        studentDAO.addStudent(student);

        =====================================================
        END OF OLD JDBC TESTING CODE
        =====================================================
        */


        /*
        =====================================================
        OLD FILE HANDLING TEST DATA
        =====================================================

        service.addStudent(
                new Student(
                        1,
                        "Vijay Prajapati",
                        22,
                        "Male",
                        "B.Tech CSE",
                        "vijay@gmail.com",
                        "9876543210",
                        91.5
                )
        );

        service.addStudent(
                new Student(
                        2,
                        "Rahul Sharma",
                        21,
                        "Male",
                        "B.Tech CSE",
                        "rahul@gmail.com",
                        "9876543211",
                        88.0
                )
        );

        // Other old test students...

        service.viewStudents();

        =====================================================
        END OF OLD FILE HANDLING TEST DATA
        =====================================================
        */


        // =====================================================
        // NEW CODE - JDBC MENU DRIVEN APPLICATION
        // =====================================================

        while (true) {

            System.out.println("\n=================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {


                // =============================================
                // 1. ADD STUDENT
                // =============================================

                case 1:

                    System.out.print("Enter ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age : ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Gender : ");
                    String gender = sc.nextLine();

                    System.out.print("Enter Course : ");
                    String course = sc.nextLine();

                    System.out.print("Enter Email : ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone : ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Marks : ");
                    double marks = sc.nextDouble();


                    Student student = new Student(
                            id,
                            name,
                            age,
                            gender,
                            course,
                            email,
                            phone,
                            marks
                    );


                    // StudentService
                    //      ↓
                    // StudentDAO
                    //      ↓
                    // MySQL

                    service.addStudent(student);

                    break;


                // =============================================
                // 2. VIEW ALL STUDENTS
                // =============================================

                case 2:

                    service.viewStudents();

                    break;


                // =============================================
                // 3. SEARCH STUDENT BY ID
                // =============================================

                case 3:

                    System.out.print("Enter Student ID : ");
                    int searchId = sc.nextInt();

                    service.searchStudent(searchId);

                    break;


                // =============================================
                // 4. UPDATE STUDENT
                // =============================================

                case 4:

                    System.out.print("Enter Student ID To Update : ");
                    int updateId = sc.nextInt();
                    sc.nextLine();


                    System.out.print("Enter New Name : ");
                    String newName = sc.nextLine();


                    System.out.print("Enter New Age : ");
                    int newAge = sc.nextInt();
                    sc.nextLine();


                    System.out.print("Enter New Gender : ");
                    String newGender = sc.nextLine();


                    System.out.print("Enter New Course : ");
                    String newCourse = sc.nextLine();


                    System.out.print("Enter New Email : ");
                    String newEmail = sc.nextLine();


                    System.out.print("Enter New Phone : ");
                    String newPhone = sc.nextLine();


                    System.out.print("Enter New Marks : ");
                    double newMarks = sc.nextDouble();


                    Student updatedStudent = new Student(
                            updateId,
                            newName,
                            newAge,
                            newGender,
                            newCourse,
                            newEmail,
                            newPhone,
                            newMarks
                    );


                    service.updateStudent(updatedStudent);

                    break;


                // =============================================
                // 5. DELETE STUDENT
                // =============================================

                case 5:

                    System.out.print("Enter Student ID To Delete : ");
                    int deleteId = sc.nextInt();

                    service.deleteStudent(deleteId);

                    break;


                // =============================================
                // 6. EXIT
                // =============================================

                case 6:

                    System.out.println("Thank You...");
                    sc.close();

                    return;


                // =============================================
                // INVALID CHOICE
                // =============================================

                default:

                    System.out.println("Invalid Choice");

            }
        }
    }
}