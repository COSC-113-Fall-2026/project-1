package project1;

import java.util.Scanner;

public class AdministratorConsole {

    public static void main(String[] args) {
        AccountManager manager = new AccountManager("data/users.txt");
        StudentManager students = new StudentManager("data/students.txt");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Academic Advisement - Account Management Demo");
        while (true) {
            System.out.println("\n1. Log in");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            if (choice.equals("0")) {
                System.out.println("Goodbye!");
                break;
            }
            if (!choice.equals("1")) {
                System.out.println("Invalid option.");
                continue;
            }

            System.out.print("Username: ");
            String username = scanner.nextLine().trim();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            UserAccount account = manager.login(username, password);

            if (account == null) {
                System.out.println("Invalid username or password.");
            } else if (account.getRole().equals("ADMIN")) {
                System.out.println("Administrator login successful.");
                runAdminMenu(scanner, manager, students);
            
} else if (account.getRole().equals("FACULTY")) {
    System.out.println("Faculty login successful for " + account.getUsername() + ".");

    CourseManager courses = new CourseManager(
            "data/courses.txt", "data/enrollments.txt");

    TranscriptManager transcripts = new TranscriptManager(
            "data/transcripts.txt");

    AdvisorManager advisors = new AdvisorManager("data/advisors.txt");

    FacultyAcademicMenu.run(scanner, account.getFacultyId(),
            students, courses, transcripts, advisors);
} else {
    System.out.println("Invalid account role.");
}
        }
    }

    public static void runAdminMenu(Scanner scanner, AccountManager manager) {
        runAdminMenu(scanner, manager, new StudentManager("data/students.txt"));
    }

    public static void runAdminMenu(Scanner scanner, AccountManager manager,
                                    StudentManager students) {
        FacultyManager faculty = new FacultyManager("data/faculty.txt");
        AdvisorManager advisors = new AdvisorManager("data/advisors.txt");
        while (true) {
            System.out.println("\n--- Administrator Menu ---");
            System.out.println("1. View faculty login accounts");
            System.out.println("2. Create faculty login account");
            System.out.println("3. Update faculty account password");
            System.out.println("4. Add student");
            System.out.println("5. View students");
            System.out.println("6. Update student");
            System.out.println("7. Add faculty profile");
            System.out.println("8. View faculty profiles");
            System.out.println("9. Update faculty profile");
            System.out.println("10. Assign student advisor");
            System.out.println("11. Reassign student advisor");
            System.out.println("12. View advisor assignments");
            System.out.println("0. Log out");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    manager.showFacultyAccounts();
                    break;
                case "2":
                    System.out.print("New username: ");
                    String username = scanner.nextLine().trim();
                    System.out.print("New password: ");
                    String password = scanner.nextLine();
                    System.out.print("Faculty ID (must match a faculty record later): ");
                    String facultyId = scanner.nextLine().trim();
                    if (manager.createFacultyAccount(username, password, facultyId)) {
                        System.out.println("Faculty account saved.");
                    }
                    break;
                case "3":
                    System.out.print("Faculty username: ");
                    String target = scanner.nextLine().trim();
                    System.out.print("New password: ");
                    String newPassword = scanner.nextLine();
                    if (manager.changeFacultyPassword(target, newPassword)) {
                        System.out.println("Password updated and saved.");
                    }
                    break;
                case "4":
                    addStudent(scanner, students);
                    break;
                case "5":
                    students.showStudents();
                    break;
                case "6":
                    updateStudent(scanner, students);
                    break;
                case "7":
                    addFaculty(scanner, faculty);
                    break;
                case "8":
                    faculty.showFaculty();
                    break;
                case "9":
                    updateFaculty(scanner, faculty);
                    break;
                case "10":
                    changeAdvisor(scanner, students, faculty, advisors, false);
                    break;
                case "11":
                    changeAdvisor(scanner, students, faculty, advisors, true);
                    break;
                case "12":
                    advisors.showAssignments();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void addStudent(Scanner scanner, StudentManager students) {
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Student name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Major: ");
        String major = scanner.nextLine().trim();
        System.out.print("Current semester: ");
        try {
            int semester = Integer.parseInt(scanner.nextLine().trim());
            if (students.addStudent(id, name, major, semester)) {
                System.out.println("Student added and saved.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid semester number.");
        }
    }

    private static void updateStudent(Scanner scanner, StudentManager students) {
        System.out.print("Student ID to update: ");
        String id = scanner.nextLine().trim();
        RegisteredStudent oldStudent = students.findStudent(id);
        if (oldStudent == null) {
            System.out.println("Student ID not found.");
            return;
        }
        System.out.println("Current record: " + oldStudent);
        System.out.print("New name (press Enter to keep current): ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = oldStudent.getName();
        System.out.print("New major (press Enter to keep current): ");
        String major = scanner.nextLine().trim();
        if (major.isEmpty()) major = oldStudent.getMajor();
        System.out.print("New semester (press Enter to keep current): ");
        String semesterText = scanner.nextLine().trim();
        try {
            int semester;
            if (semesterText.isEmpty()) {
                semester = oldStudent.getCurrentSemester();
            } else {
                semester = Integer.parseInt(semesterText);
            }
            if (students.updateStudent(id, name, major, semester)) {
                System.out.println("Student updated and saved.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid semester number.");
        }
    }
    private static void addFaculty(Scanner scanner, FacultyManager faculty) {
        System.out.print("Faculty ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Faculty name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Department: ");
        String department = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Office hours: ");
        String hours = scanner.nextLine().trim();
        if (faculty.addFaculty(id, name, department, email, hours)) {
            System.out.println("Faculty profile added and saved.");
        }
    }

    private static void updateFaculty(Scanner scanner, FacultyManager faculty) {
        System.out.print("Faculty ID to update: ");
        String id = scanner.nextLine().trim();
        FacultyProfile oldProfile = faculty.findFaculty(id);
        if (oldProfile == null) {
            System.out.println("Faculty ID not found.");
            return;
        }
        System.out.println("Current: " + oldProfile);
        System.out.print("New name (Enter to keep current): ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = oldProfile.getName();
        System.out.print("New department (Enter to keep current): ");
        String department = scanner.nextLine().trim();
        if (department.isEmpty()) department = oldProfile.getDepartment();
        System.out.print("New email (Enter to keep current): ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) email = oldProfile.getEmail();
        System.out.print("New office hours (Enter to keep current): ");
        String hours = scanner.nextLine().trim();
        if (hours.isEmpty()) hours = oldProfile.getOfficeHours();
        if (faculty.updateFaculty(id, name, department, email, hours)) {
            System.out.println("Faculty profile updated and saved.");
        }
    }

    private static void changeAdvisor(Scanner scanner, StudentManager students,
                                      FacultyManager faculty, AdvisorManager advisors,
                                      boolean reassign) {
        System.out.print("Student ID: ");
        String studentId = scanner.nextLine().trim();
        System.out.print("Faculty advisor ID: ");
        String facultyId = scanner.nextLine().trim();
        boolean saved;
        if (reassign) {
            saved = advisors.reassignAdvisor(studentId, facultyId, students, faculty);
        } else {
            saved = advisors.assignAdvisor(studentId, facultyId, students, faculty);
        }
        if (saved) {
            System.out.println("Advisor assignment saved.");
        }
    }

}
