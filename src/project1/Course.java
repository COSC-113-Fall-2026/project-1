package project1;

public class Course {
    private String code;
    private String title;
    private String facultyId;
    private String[] studentIds = new String[50];
    private int studentCount = 0;

    public Course() {
        this("", "", "");
    }

    public Course(String code, String title, String facultyId) {
        this.code = code;
        this.title = title;
        this.facultyId = facultyId;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getFacultyId() {
        return facultyId;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public String getStudentId(int index) {
        return studentIds[index];
    }

    public boolean hasStudent(String studentId) {
        for (int i = 0; i < studentCount; i++) {
            if (studentIds[i].equalsIgnoreCase(studentId)) {
                return true;
            }
        }
        return false;
    }

    public boolean addStudent(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()
                || hasStudent(studentId) || studentCount == studentIds.length) {
            return false;
        }
        studentIds[studentCount] = studentId;
        studentCount++;
        return true;
    }

    public void removeStudent(String studentId) {
        for (int i = 0; i < studentCount; i++) {
            if (studentIds[i].equalsIgnoreCase(studentId)) {
                for (int j = i; j < studentCount - 1; j++) {
                    studentIds[j] = studentIds[j + 1];
                }
                studentCount--;
                studentIds[studentCount] = null;
                return;
            }
        }
    }
    @Override
    public String toString() {
        return code + " - " + title + " (Faculty: " + facultyId + ")";
    }
}
