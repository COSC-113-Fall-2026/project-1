package project1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

// Keeps advisor assignments in a separate file so existing student code stays unchanged.
public class AdvisorManager {
    private String[] studentIds = new String[100];
    private String[] facultyIds = new String[100];
    private int count = 0;
    private String filename;

    public AdvisorManager(String filename) {
        this.filename = filename;
        loadAssignments();
    }

    private int findIndex(String studentId) {
        for (int i = 0; i < count; i++) {
            if (studentIds[i].equalsIgnoreCase(studentId)) return i;
        }
        return -1;
    }

    public String getAdvisorId(String studentId) {
        int index = findIndex(studentId);
        return index == -1 ? null : facultyIds[index];
    }

    public boolean isAssignedTo(String studentId, String facultyId) {
        String assignedId = getAdvisorId(studentId);
        return assignedId != null && assignedId.equalsIgnoreCase(facultyId);
    }

    public boolean assignAdvisor(String studentId, String facultyId,
                                 StudentManager students, FacultyManager faculty) {
        if (students.findStudent(studentId) == null) {
            System.out.println("Student ID not found.");
            return false;
        }
        if (faculty.findFaculty(facultyId) == null) {
            System.out.println("Faculty ID not found.");
            return false;
        }
        if (findIndex(studentId) != -1) {
            System.out.println("Student already has an advisor. Use Reassign Advisor.");
            return false;
        }
        if (count == studentIds.length) {
            System.out.println("Advisor assignment list is full.");
            return false;
        }
        studentIds[count] = studentId;
        facultyIds[count] = facultyId;
        count++;
        if (!saveAssignments()) {
            count--;
            studentIds[count] = null;
            facultyIds[count] = null;
            return false;
        }
        return true;
    }

    public boolean reassignAdvisor(String studentId, String facultyId,
                                   StudentManager students, FacultyManager faculty) {
        int index = findIndex(studentId);
        if (index == -1) {
            System.out.println("Student has no advisor yet. Use Assign Advisor.");
            return false;
        }
        if (students.findStudent(studentId) == null || faculty.findFaculty(facultyId) == null) {
            System.out.println("Student ID or faculty ID not found.");
            return false;
        }
        String oldId = facultyIds[index];
        facultyIds[index] = facultyId;
        if (!saveAssignments()) {
            facultyIds[index] = oldId;
            return false;
        }
        return true;
    }

    public void showAssignments() {
        if (count == 0) {
            System.out.println("No advisor assignments found.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println("Student " + studentIds[i] + " -> Advisor " + facultyIds[i]);
        }
    }

    // Teammate building the faculty menu can use this after checking faculty login ID.
    public void showAdvisees(String facultyId) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (facultyIds[i].equalsIgnoreCase(facultyId)) {
                System.out.println(studentIds[i]);
                found = true;
            }
        }
        if (!found) System.out.println("No assigned advisees found.");
    }

    public void loadAssignments() {
        count = 0;
        try {
            Scanner input = new Scanner(new File(filename));
            while (input.hasNextLine() && count < studentIds.length) {
                String line = input.nextLine();
                if (line.trim().isEmpty()) continue;
                String[] data = line.split("\\|", -1);
                if (data.length == 2 && !data[0].trim().isEmpty()
                        && !data[1].trim().isEmpty()
                        && findIndex(data[0]) == -1) {
                    studentIds[count] = data[0];
                    facultyIds[count] = data[1];
                    count++;
                } else {
                    System.out.println("Skipping invalid or duplicate advisor assignment.");
                }
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not find " + filename);
        }
    }

    public boolean saveAssignments() {
        try {
            PrintWriter output = new PrintWriter(filename);
            for (int i = 0; i < count; i++) {
                output.println(studentIds[i] + "|" + facultyIds[i]);
            }
            output.close();
            if (output.checkError()) {
                System.out.println("Error writing advisor assignments.");
                return false;
            }
            return true;
        } catch (FileNotFoundException e) {
            System.out.println("Could not save advisor assignments.");
            return false;
        }
    }
}
