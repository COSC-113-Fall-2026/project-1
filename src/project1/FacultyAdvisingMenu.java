package project1;

import java.util.Scanner;

public class FacultyAdvisingMenu {
    public static void run(Scanner input, String loggedInFacultyId,
                           StudentManager students, AdvisorManager advisors) {
        FacultyManager faculty = new FacultyManager("data/faculty.txt");
        FacultyAdvisingManager advising =
                new FacultyAdvisingManager("data/advising.txt");

        while (true) {
            System.out.println("\n--- Faculty Profile and Advising ---");
            System.out.println("1. View my profile");
            System.out.println("2. Update my email");
            System.out.println("3. Update my office hours");
            System.out.println("4. View my advisees");
            System.out.println("5. Create an advising form");
            System.out.println("6. View saved advising forms");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    FacultyProfile profile = faculty.findFaculty(loggedInFacultyId);
                    if (profile == null) {
                        System.out.println("Faculty profile not found. Ask the administrator to add it.");
                    } else {
                        System.out.println(profile);
                    }
                    break;
                case "2":
                    updateProfile(input, loggedInFacultyId, faculty, true);
                    break;
                case "3":
                    updateProfile(input, loggedInFacultyId, faculty, false);
                    break;
                case "4":
                    advisors.showAdvisees(loggedInFacultyId);
                    break;
                case "5":
                    createForm(input, loggedInFacultyId, students, faculty,
                            advisors, advising);
                    break;
                case "6":
                    System.out.print("Student ID: ");
                    String studentId = input.nextLine().trim();
                    advising.showRecords(studentId, loggedInFacultyId,
                            students, faculty, advisors);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void updateProfile(Scanner input, String facultyId,
                                      FacultyManager faculty, boolean changeEmail) {
        FacultyProfile profile = faculty.findFaculty(facultyId);
        if (profile == null) {
            System.out.println("Faculty profile not found. Ask the administrator to add it.");
            return;
        }
        System.out.print(changeEmail ? "New email: " : "New office hours: ");
        String newValue = input.nextLine().trim();
        boolean saved;
        if (changeEmail) {
            saved = faculty.updateFaculty(facultyId, profile.getName(),
                    profile.getDepartment(), newValue, profile.getOfficeHours());
        } else {
            saved = faculty.updateFaculty(facultyId, profile.getName(),
                    profile.getDepartment(), profile.getEmail(), newValue);
        }
        if (saved) System.out.println("Faculty profile updated and saved.");
    }

    private static void createForm(Scanner input, String loggedInFacultyId,
                                   StudentManager students, FacultyManager faculty,
                                   AdvisorManager advisors,
                                   FacultyAdvisingManager advising) {
        FacultyProfile profile = faculty.findFaculty(loggedInFacultyId);
        if (profile == null) {
            System.out.println("Faculty profile not found. Ask the administrator to add it.");
            return;
        }
        System.out.print("Student ID: ");
        String studentId = input.nextLine().trim();
        if (students.findStudent(studentId) == null) {
            System.out.println("Student ID not found.");
            return;
        }
        if (!advisors.isAssignedTo(studentId, loggedInFacultyId)) {
            System.out.println("Access denied. This student is not your advisee.");
            return;
        }
        RegisteredStudent student = students.findStudent(studentId);
        System.out.println("Advising for " + student.getName() + " (" + studentId + ")");
        System.out.print("Date (YYYY-MM-DD): ");
        String date = input.nextLine().trim();
        System.out.print("Approved courses (separate with commas): ");
        String approved = input.nextLine().trim();
        System.out.print("Alternate courses (separate with commas): ");
        String alternate = input.nextLine().trim();
        System.out.print("Advising notes: ");
        String notes = input.nextLine().trim();

        AdvisingRecord record = new AdvisingRecord(
                studentId, loggedInFacultyId, date, notes);
        record.setApprovedCourses(approved);
        record.setAlternateCourses(alternate);
        if (advising.addRecord(record, loggedInFacultyId, students, advisors)) {
            
            FacultyMember advisor = new FacultyAdvisor(loggedInFacultyId,
                    profile.getName(), profile.getDepartment(), profile.getEmail(), 0);
            advisor.completeAdvisingForm(record);
            System.out.println("Advising form saved.");
        }
    }
}
