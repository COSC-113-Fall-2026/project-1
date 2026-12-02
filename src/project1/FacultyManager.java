package project1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class FacultyManager {
    private FacultyProfile[] faculty = new FacultyProfile[100];
    private int count = 0;
    private String filename;

    public FacultyManager(String filename) {
        this.filename = filename;
        loadFaculty();
    }

    private boolean valid(String text) {
        return text != null && !text.trim().isEmpty()
                && !text.contains("|") && !text.contains("\n")
                && !text.contains("\r");
    }

    public FacultyProfile findFaculty(String id) {
        for (int i = 0; i < count; i++) {
            if (faculty[i].getId().equalsIgnoreCase(id)) {
                return faculty[i];
            }
        }
        return null;
    }

    public boolean addFaculty(String id, String name, String department,
                              String email, String officeHours) {
        if (!valid(id) || !valid(name) || !valid(department)
                || !valid(email) || !valid(officeHours)) {
            System.out.println("All faculty fields are required (no | characters).");
            return false;
        }
        if (findFaculty(id) != null) {
            System.out.println("That faculty ID already exists.");
            return false;
        }
        if (count >= faculty.length) {
            System.out.println("Faculty list is full.");
            return false;
        }
        faculty[count] = new FacultyProfile(id, name, department, email, officeHours);
        count++;
        if (!saveFaculty()) {
            count--;
            faculty[count] = null;
            return false;
        }
        return true;
    }

    public void showFaculty() {
        if (count == 0) {
            System.out.println("No faculty records found.");
        } else {
            for (int i = 0; i < count; i++) {
                System.out.println(faculty[i]);
            }
        }
    }

    public boolean updateFaculty(String id, String name, String department,
                                 String email, String officeHours) {
        if (!valid(name) || !valid(department)
                || !valid(email) || !valid(officeHours)) {
            System.out.println("Invalid faculty information.");
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (faculty[i].getId().equalsIgnoreCase(id)) {
                FacultyProfile oldProfile = faculty[i];
                faculty[i] = new FacultyProfile(oldProfile.getId(), name,
                        department, email, officeHours);
                if (!saveFaculty()) {
                    faculty[i] = oldProfile;
                    return false;
                }
                return true;
            }
        }
        System.out.println("Faculty ID not found.");
        return false;
    }

    public void loadFaculty() {
        count = 0;
        try {
            Scanner input = new Scanner(new File(filename));
            while (input.hasNextLine() && count < faculty.length) {
                String line = input.nextLine();
                if (line.trim().isEmpty()) continue;
                String[] data = line.split("\\|", -1);
                if (data.length == 5 && valid(data[0]) && valid(data[1])
                        && valid(data[2]) && valid(data[3]) && valid(data[4])
                        && findFaculty(data[0]) == null) {
                    faculty[count] = new FacultyProfile(data[0], data[1],
                            data[2], data[3], data[4]);
                    count++;
                } else {
                    System.out.println("Skipping invalid or duplicate faculty record.");
                }
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not find " + filename);
        }
    }

    public boolean saveFaculty() {
        try {
            PrintWriter output = new PrintWriter(filename);
            for (int i = 0; i < count; i++) {
                output.println(faculty[i].toFileLine());
            }
            output.close();
            if (output.checkError()) {
                System.out.println("Error writing faculty records.");
                return false;
            }
            return true;
        } catch (FileNotFoundException e) {
            System.out.println("Could not save faculty records.");
            return false;
        }
    }
}
