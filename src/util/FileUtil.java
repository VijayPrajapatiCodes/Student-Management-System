package util;

import model.Student;

import java.io.*;
import java.util.ArrayList;

public class FileUtil {

    // File Name
    private static final String FILE_NAME = "students.dat";

    // Save Students
    public static void saveStudents(ArrayList<Student> students) {

        try {

            FileOutputStream fos = new FileOutputStream(FILE_NAME);

            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(students);

            oos.close();
            fos.close();

            System.out.println("Students Saved Successfully.");

        } catch (IOException e) {

            System.out.println("Error Saving Students : " + e.getMessage());

        }

    }

    // Load Students
    @SuppressWarnings("unchecked")
    public static ArrayList<Student> loadStudents() {

        try {

            File file = new File(FILE_NAME);

            // Agar file nahi bani hai
            if (!file.exists()) {
                return new ArrayList<>();
            }

            FileInputStream fis = new FileInputStream(FILE_NAME);

            ObjectInputStream ois = new ObjectInputStream(fis);

            ArrayList<Student> students =
                    (ArrayList<Student>) ois.readObject();

            ois.close();
            fis.close();

            return students;

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Error Loading Students : " + e.getMessage());

            return new ArrayList<>();
        }

    }

}