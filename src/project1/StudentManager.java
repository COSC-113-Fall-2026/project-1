package project1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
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

    public boolean addStudent(String id, String name, String major, int semester) {
        if (id == null || name == null || major == null ||
                id.trim().isEmpty() || name.trim().isEmpty() || major.trim().isEmpty() ||
                id.contains("|") || name.contains("|") || major.contains("|") ||
                id.contains("\n") || name.contains("\n") || major.contains("\n") ||
                semester < 1) {
            System.out.println("Invalid student information.");
            return false;
        }

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists.");
            return false;
        }

        if (count == students.length) {
            System.out.println("Student list is full.");
            return false;
        }

        students[count] = new RegisteredStudent(id, name, major, semester);
        count++;

        if (!saveStudents()) {
            count--;
            students[count] = null;
            return false;
        }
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

    public boolean updateStudent(String id, String name, String major, int semester) {
        RegisteredStudent student = findStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
            return false;
        }

        if (name == null || major == null || name.trim().isEmpty() || major.trim().isEmpty() ||
                name.contains("|") || major.contains("|") ||
                name.contains("\n") || major.contains("\n") || semester < 1) {
            System.out.println("Invalid student information.");
            return false;
        }

        for (int i = 0; i < count; i++) {
            if (students[i] == student) {
                RegisteredStudent updated = new RegisteredStudent(id, name, major, semester);
                updated.assignAdvisor(student.getAdvisor());
                students[i] = updated;

                if (!saveStudents()) {
                    students[i] = student;
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public void loadStudents() {
        count = 0;
        try {
            Scanner input = new Scanner(new File(filename));

            while (input.hasNextLine() && count < students.length) {
                String line = input.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] data = line.split("\\|", -1);

                if (data.length != 4) {
                    System.out.println("Skipping invalid student record.");
                    continue;
                }

                try {
                    int semester = Integer.parseInt(data[3]);
                    if (!data[0].isEmpty() && !data[1].isEmpty() && !data[2].isEmpty()
                            && semester >= 1 && findStudent(data[0]) == null) {
                        students[count] = new RegisteredStudent(
                                data[0], data[1], data[2], semester);
                        count++;
                    } else {
                        System.out.println("Skipping invalid or duplicate student record.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Skipping student with invalid semester.");
                }
            }
            input.close();

        } catch (FileNotFoundException e) {
            System.out.println("Could not find " + filename);
        }
    }

    public boolean saveStudents() {
        try {
            FileWriter writer = new FileWriter(filename);
            for (int i = 0; i < count; i++) {
                writer.write(students[i].toFileLine() + "\n");
            }
            writer.close();
            return true;
        } catch (IOException e) {
            System.out.println("Error saving student records.");
            return false;
        }
    }
}
