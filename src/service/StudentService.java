package service;

import dao.StudentDAO;
import model.Student;

// ==========================
// OLD IMPORTS - FILE HANDLING
// ==========================
// import util.FileUtil;
// import java.util.ArrayList;
// import java.util.List;

public class StudentService {

    // ==========================================
    // OLD CODE - ARRAYLIST + FILE HANDLING
    // ==========================================

    // private ArrayList<Student> students;


    // ==========================================
    // NEW CODE - JDBC
    // ==========================================

    private StudentDAO studentDAO;


    public StudentService() {

        // ==========================================
        // OLD CODE
        // ==========================================

        // students = new ArrayList<>();

        // Program start hote hi file se
        // saare students load hote the

        // students = FileUtil.loadStudents();


        // ==========================================
        // NEW CODE - JDBC
        // ==========================================

        // Ab data ArrayList/File me store nahi hoga.
        // StudentDAO directly MySQL database se baat karega.

        studentDAO = new StudentDAO();
    }


    // ==================================================
    // ADD STUDENT
    // ==================================================

    public void addStudent(Student student) {

        /*
        // ==========================================
        // OLD CODE - FILE HANDLING
        // ==========================================

        // Duplicate ID Check
        if (findById(student.getId()) != null) {
            System.out.println("Student ID Already Exists.");
            return;
        }

        // Student ArrayList me add hota tha
        students.add(student);

        // Student list file me save hoti thi
        FileUtil.saveStudents(students);

        System.out.println("Student Added Successfully.");
        */


        // ==========================================
        // NEW CODE - JDBC
        // ==========================================

        studentDAO.addStudent(student);
    }


    // ==================================================
    // VIEW ALL STUDENTS
    // ==================================================

    public void viewStudents() {

        /*
        // ==========================================
        // OLD CODE - FILE HANDLING
        // ==========================================

        // Agar list empty ho
        if (students.isEmpty()) {
            System.out.println("No Student Found");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
        */


        // ==========================================
        // NEW CODE - JDBC
        // ==========================================

        studentDAO.viewAllStudents();
    }


    // ==================================================
    // SEARCH STUDENT BY ID
    // ==================================================

    public void searchStudent(int id) {

        /*
        // ==========================================
        // OLD CODE - FILE HANDLING
        // ==========================================

        Student student = findById(id);

        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student Not Found");
        }
        */


        // ==========================================
        // NEW CODE - JDBC
        // ==========================================

        studentDAO.searchStudentById(id);
    }


    // ==================================================
    // UPDATE STUDENT
    // ==================================================

    /*
    // ==========================================
    // OLD JDBC CODE - HARDCODED UPDATE
    // ==========================================

    public void updateStudent(int id) {

        // Abhi temporary hardcoded Student object
        // Main.java se Scanner input nahi liya ja raha tha

        Student student = new Student(
                id,
                "Updated Name",
                23,
                "Male",
                "B.Tech AI",
                "updated@gmail.com",
                "9999999999",
                95.5
        );

        studentDAO.updateStudent(student);
    }
    */


    /*
    // ==========================================
    // OLD CODE - FILE HANDLING
    // ==========================================

    public void updateStudent(int id) {

        Student student = findById(id);

        if (student != null) {

            // TEMP UPDATE (Hardcoded)

            student.setName("Updated Name");
            student.setAge(23);
            student.setGender("Male");
            student.setCourse("B.Tech AI");
            student.setEmail("updated@gmail.com");
            student.setPhone("9999999999");
            student.setMarks(95.5);

            // File me updated data save hota tha
            FileUtil.saveStudents(students);

            System.out.println("Student Updated Successfully.");

        } else {

            System.out.println("Student Not Found");

        }
    }
    */


    // ==========================================
    // NEW CODE - JDBC UPDATE
    // ==========================================

    public void updateStudent(Student student) {

        // Main.java Scanner se updated data lega
        // aur Student object yahan bhejega

        studentDAO.updateStudent(student);
    }


    // ==================================================
    // DELETE STUDENT
    // ==================================================

    public void deleteStudent(int id) {

        /*
        // ==========================================
        // OLD CODE - FILE HANDLING
        // ==========================================

        Student student = findById(id);

        if (student != null) {

            students.remove(student);

            // File me updated list save hoti thi
            FileUtil.saveStudents(students);

            System.out.println("Deleted Successfully");

        } else {

            System.out.println("Student Not Found");

        }
        */


        // ==========================================
        // NEW CODE - JDBC
        // ==========================================

        studentDAO.deleteStudent(id);
    }


    // ==================================================
    // HELPER METHOD - FIND STUDENT BY ID
    // ==================================================

    /*
    // ==========================================
    // OLD CODE - ARRAYLIST SEARCH
    // ==========================================

    private Student findById(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }
    */

}