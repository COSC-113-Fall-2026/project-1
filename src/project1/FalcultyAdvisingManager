package project1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FacultyAdvisingManager {
    private AdvisingRecord[] records = new AdvisingRecord[200];
    private int count = 0;
    private String filename;

    public FacultyAdvisingManager(String filename) {
        this.filename = filename;
        loadRecords();
    }

    private boolean valid(String value) {
        return value != null && !value.trim().isEmpty()
                && !value.contains("|") && !value.contains("\n")
                && !value.contains("\r");
    }

    private boolean duplicate(String studentId, String facultyId, String date) {
        for (int i = 0; i < count; i++) {
            if (records[i].getStudentID().equalsIgnoreCase(studentId)
                    && records[i].getFacultyID().equalsIgnoreCase(facultyId)
                    && records[i].getAdvisingDate().equalsIgnoreCase(date)) {
                return true;
            }
        }
        return false;
    }

    public boolean addRecord(AdvisingRecord record, String loggedInFacultyId,
                             StudentManager students, AdvisorManager advisors) {
        if (record == null || !valid(record.getStudentID())
                || !valid(record.getFacultyID()) || !valid(record.getAdvisingDate())
                || !valid(record.getAdvisingNotes())
                || !valid(record.getApprovedCourses())
                || !valid(record.getAlternateCourses())) {
            System.out.println("All advising form fields are required (do not use |).");
            return false;
        }
        if (!record.getFacultyID().equalsIgnoreCase(loggedInFacultyId)) {
            System.out.println("Access denied. Incorrect faculty ID.");
            return false;
        }
        if (students.findStudent(record.getStudentID()) == null) {
            System.out.println("Student ID not found.");
            return false;
        }
        if (!advisors.isAssignedTo(record.getStudentID(), loggedInFacultyId)) {
            System.out.println("Access denied. This student is not your advisee.");
            return false;
        }
        if (duplicate(record.getStudentID(), record.getFacultyID(),
                record.getAdvisingDate())) {
            System.out.println("An advising form already exists for this student and date.");
            return false;
        }
        if (count >= records.length) {
            System.out.println("The advising records list is full.");
            return false;
        }

        records[count] = record;
        count++;
        if (!saveRecords()) {
            count--;
            records[count] = null;
            return false;
        }
        return true;
    }

    public void showRecords(String studentId, String loggedInFacultyId,
                            StudentManager students, FacultyManager faculty,
                            AdvisorManager advisors) {
        RegisteredStudent student = students.findStudent(studentId);
        if (student == null) {
            System.out.println("Student ID not found.");
            return;
        }
        if (!advisors.isAssignedTo(studentId, loggedInFacultyId)) {
            System.out.println("Access denied. This student is not your advisee.");
            return;
        }
        FacultyProfile profile = faculty.findFaculty(loggedInFacultyId);
        boolean found = false;
        for (int i = 0; i < count; i++) {
            AdvisingRecord record = records[i];
            if (record.getStudentID().equalsIgnoreCase(studentId)
                    && record.getFacultyID().equalsIgnoreCase(loggedInFacultyId)) {
                found = true;
                System.out.println("\n--- Saved Advising Form ---");
                System.out.println("Student: " + student.getName()
                        + " (" + student.getId() + ")");
                System.out.println("Major: " + student.getMajor()
                        + ", Semester: " + student.getCurrentSemester());
                System.out.println("Advisor: "
                        + (profile == null ? loggedInFacultyId
                        : profile.getName() + " (" + loggedInFacultyId + ")"));
                System.out.println("Date: " + record.getAdvisingDate());
                System.out.println("Approved courses: " + record.getApprovedCourses());
                System.out.println("Alternate courses: " + record.getAlternateCourses());
                System.out.println("Notes: " + record.getAdvisingNotes());
            }
        }
        if (!found) {
            System.out.println("No saved advising forms for this student.");
        }
    }

    private void loadRecords() {
        count = 0;
        try {
            Scanner input = new Scanner(new File(filename));
            while (input.hasNextLine() && count < records.length) {
                String line = input.nextLine();
                if (line.trim().isEmpty()) continue;
                String[] fields = line.split("\\|", -1);
                if (fields.length != 6 || !valid(fields[0]) || !valid(fields[1])
                        || !valid(fields[2]) || !valid(fields[3])
                        || !valid(fields[4]) || !valid(fields[5])
                        || duplicate(fields[0], fields[1], fields[2])) {
                    System.out.println("Skipping invalid or duplicate advising record.");
                    continue;
                }
                AdvisingRecord record = new AdvisingRecord(
                        fields[0], fields[1], fields[2], fields[3]);
                record.setApprovedCourses(fields[4]);
                record.setAlternateCourses(fields[5]);
                records[count] = record;
                count++;
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not find " + filename
                    + ". Create an empty advising.txt file in the data folder.");
        }
    }

    private boolean saveRecords() {
        try {
            FileWriter writer = new FileWriter(filename);
            for (int i = 0; i < count; i++) {
                AdvisingRecord record = records[i];
                writer.write(record.getStudentID() + "|" + record.getFacultyID()
                        + "|" + record.getAdvisingDate() + "|"
                        + record.getAdvisingNotes() + "|"
                        + record.getApprovedCourses() + "|"
                        + record.getAlternateCourses() + "\n");
            }
            writer.close();
            return true;
        } catch (IOException e) {
            System.out.println("Could not save advising records.");
            return false;
        }
    }
}
