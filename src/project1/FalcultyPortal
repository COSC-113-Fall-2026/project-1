package project1;

import java.util.Scanner;

public class FacultyPortal {
    public static void run(Scanner input, String loggedInFacultyId,
                           StudentManager students, CourseManager courses,
                           TranscriptManager transcripts, AdvisorManager advisors) {
        while (true) {
            System.out.println("\n  Faculty Portal  ");
            System.out.println("1. Courses, rosters and transcripts");
            System.out.println("2. Faculty profile and advising");
            System.out.println("0. Log out");
            System.out.print("Choice: ");
            String choice = input.nextLine().trim();
            switch (choice) {
                case "1":
                    FacultyAcademicMenu.run(input, loggedInFacultyId,
                            students, courses, transcripts, advisors);
                    break;
                case "2":
                    FacultyAdvisingMenu.run(input, loggedInFacultyId,
                            students, advisors);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
