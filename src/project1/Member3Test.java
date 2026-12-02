package project1;

import java.util.Scanner;

// TEST ONLY: F001 is hardcoded so Member 3 can test before Member 2 finishes login.
// Do not use this class as the final application's login system.
public class Member3Test {
    public static void main(String[] args) {
        StudentManager students = new StudentManager("data/students.txt");
        CourseManager courses = new CourseManager("data/courses.txt", "data/enrollments.txt");
        TranscriptManager transcripts = new TranscriptManager("data/transcripts.txt");
        AdvisorManager advisors = new AdvisorManager("data/advisors.txt");
        Scanner input = new Scanner(System.in);

        System.out.println("TEST MODE ONLY: Faculty ID F001");
        FacultyAcademicMenu.run(input, "F001", students, courses, transcripts, advisors);
        input.close();
    }
}
