package project1;

import java.util.Scanner;

public class FacultyAcademicMenu {
    public static void run(Scanner input, String loggedInFacultyId,
                           StudentManager students, CourseManager courses,
                           TranscriptManager transcripts, AdvisorManager advisors) {
        while (true) {
            System.out.println("\n Faculty Academic Menu ");
            System.out.println("1. View my courses");
            System.out.println("2. View my course roster");
            System.out.println("3. View advisee transcript");
            System.out.println("0. Back");
            System.out.print("Choice: ");
            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    courses.showFacultyCourses(loggedInFacultyId);
                    break;
                case "2":
                    System.out.print("Course code: ");
                    String courseCode = input.nextLine().trim();
                    courses.showRoster(courseCode, loggedInFacultyId, students);
                    break;
                case "3":
                    System.out.print("Student ID: ");
                    String studentId = input.nextLine().trim();
                    transcripts.showTranscript(studentId, loggedInFacultyId,
                            advisors, students);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
