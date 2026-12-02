package project1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class CourseManager {
    private Course[] courses = new Course[50];
    private int count = 0;
    private String coursesFile;
    private String enrollmentsFile;

    public CourseManager(String coursesFile, String enrollmentsFile) {
        this.coursesFile = coursesFile;
        this.enrollmentsFile = enrollmentsFile;
        loadCourses();
        loadEnrollments();
    }

    private boolean valid(String text) {
        return text != null && !text.trim().isEmpty()
                && !text.contains("|") && !text.contains("\n");
    }

    public Course findCourse(String code) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getCode().equalsIgnoreCase(code)) {
                return courses[i];
            }
        }
        return null;
    }

    public boolean addCourse(String code, String title, String facultyId) {
        if (!valid(code) || !valid(title) || !valid(facultyId)
                || findCourse(code) != null || count == courses.length) {
            System.out.println("Invalid course or duplicate course code.");
            return false;
        }
        courses[count] = new Course(code, title, facultyId);
        count++;
        if (!saveCourses()) {
            count--;
            courses[count] = null;
            return false;
        }
        return true;
    }

    public boolean enrollStudent(String courseCode, String studentId,
                                 StudentManager students) {
        Course course = findCourse(courseCode);
        if (course == null || students.findStudent(studentId) == null) {
            System.out.println("Course or student ID not found.");
            return false;
        }
        if (!course.addStudent(studentId)) {
            System.out.println("Student is already enrolled or roster is full.");
            return false;
        }
        if (!saveEnrollments()) {
            course.removeStudent(studentId);
            return false;
        }
        return true;
    }

    
    public void showFacultyCourses(String facultyId) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (courses[i].getFacultyId().equalsIgnoreCase(facultyId)) {
                System.out.println(courses[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No assigned courses found.");
        }
    }

  
    public void showRoster(String courseCode, String facultyId,
                           StudentManager students) {
        Course course = findCourse(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        if (!course.getFacultyId().equalsIgnoreCase(facultyId)) {
            System.out.println("Access denied. This is not your course.");
            return;
        }
        System.out.println("Roster for " + course.getCode() + " - " + course.getTitle());
        if (course.getStudentCount() == 0) {
            System.out.println("No students enrolled.");
        }
        for (int i = 0; i < course.getStudentCount(); i++) {
            String studentId = course.getStudentId(i);
            RegisteredStudent student = students.findStudent(studentId);
            if (student != null) {
                System.out.println(studentId + " - " + student.getName());
            } else {
                System.out.println(studentId + " - Student record not found");
            }
        }
    }

    public void loadCourses() {
        count = 0;
        try {
            Scanner input = new Scanner(new File(coursesFile));
            while (input.hasNextLine() && count < courses.length) {
                String line = input.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length == 3 && valid(parts[0]) && valid(parts[1])
                        && valid(parts[2]) && findCourse(parts[0]) == null) {
                    courses[count] = new Course(parts[0], parts[1], parts[2]);
                    count++;
                } else {
                    System.out.println("Skipping invalid or duplicate course.");
                }
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("Course file not found: " + coursesFile);
        }
    }

    public void loadEnrollments() {
        try {
            Scanner input = new Scanner(new File(enrollmentsFile));
            while (input.hasNextLine()) {
                String line = input.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length == 2) {
                    Course course = findCourse(parts[0]);
                    if (course == null || !course.addStudent(parts[1])) {
                        System.out.println("Skipping invalid or duplicate enrollment.");
                    }
                } else {
                    System.out.println("Skipping invalid enrollment.");
                }
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("Enrollment file not found: " + enrollmentsFile);
        }
    }

    public boolean saveCourses() {
        try {
            FileWriter writer = new FileWriter(coursesFile);
            for (int i = 0; i < count; i++) {
                writer.write(courses[i].getCode() + "|"
                        + courses[i].getTitle() + "|"
                        + courses[i].getFacultyId() + "\n");
            }
            writer.close();
            return true;
        } catch (IOException e) {
            System.out.println("Error saving courses.");
            return false;
        }
    }

    public boolean saveEnrollments() {
        try {
            FileWriter writer = new FileWriter(enrollmentsFile);
            for (int i = 0; i < count; i++) {
                for (int j = 0; j < courses[i].getStudentCount(); j++) {
                    writer.write(courses[i].getCode() + "|"
                            + courses[i].getStudentId(j) + "\n");
                }
            }
            writer.close();
            return true;
        } catch (IOException e) {
            System.out.println("Error saving enrollments.");
            return false;
        }
    }
}
