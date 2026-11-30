package project1;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
public class StudentManager {
    private RegisteredStudent[] students = new RegisteredStudent[100];
    private int count = 0;
    private String filename;
    public StudentManager(String filename) {
        this.filename = filename;
        loadStudents();
    }
    public RegisteredStudent findStudent(String id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId().equalsIgnoreCase(id)) {
                return students[i];
            }
        }
        return null;
    }
    public boolean addStudent(String id, String name,
                              String major, int semester) {
        if (findStudent(id) != null) {
            System.out.println("Student already exists.");
            return false;
        }
        if (count >= students.length) {
            System.out.println("Student list is full.");
            return false;
        }
        if (id.isEmpty() || name.isEmpty() || major.isEmpty()
                || id.contains("|") || name.contains("|")
                || major.contains("|") || semester < 1) {
            System.out.println("Invalid student information.");
            return false;
        }
        students[count] = new RegisteredStudent(
                id, name, major, semester);
        count++;
        saveStudents();
        return true;
    }
    public void showStudents() {
        if (count == 0) {
            System.out.println("No students found.");
        } else {
            for (int i = 0; i < count; i++) {
                System.out.println(students[i]);
            }
        }
    }
    public boolean updateStudent(String id, String name,
                                 String major, int semester) {
        RegisteredStudent student = findStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
            return false;
        }
        if (name.isEmpty() || major.isEmpty()
                || name.contains("|") || major.contains("|")
                || semester < 1) {
            System.out.println("Invalid student information.");
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (students[i] == student) {
                RegisteredStudent updated = new RegisteredStudent(
                        id, name, major, semester);
                updated.assignAdvisor(student.getAdvisor());
                students[i] = updated;
                saveStudents();
                return true;
            }
        }
        return false;
    }
    public void loadStudents() {
        try {
            Scanner input = new Scanner(new File(filename));
            while (input.hasNextLine() && count < students.length) {
                String line = input.nextLine();
                if (!line.isEmpty()) {
                    String[] data = line.split("\\|");
                    if (data.length == 4) {
                        String id = data[0];
                        String name = data[1];
                        String major = data[2];
                        int semester = Integer.parseInt(data[3]);
                        students[count] = new RegisteredStudent(
                                id, name, major, semester);
                        count++;
                    }
                }
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("Student file not found.");
        }
    }
    public void saveStudents() {
        try {
            PrintWriter output = new PrintWriter(filename);
            for (int i = 0; i < count; i++) {
                output.println(students[i].toFileLine());
            }
            output.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not save student records.");
        }
    }
}
