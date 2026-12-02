package project1;


public class Transcript {
    private String studentId;
    private String[] courseCodes = new String[30];
    private String[] grades = new String[30];
    private int count = 0;

    public Transcript() {
        this("");
    }

    public Transcript(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getCount() {
        return count;
    }

    public String getCourseCode(int index) {
        return courseCodes[index];
    }

    public String getGrade(int index) {
        return grades[index];
    }

    public boolean hasCourse(String courseCode) {
        for (int i = 0; i < count; i++) {
            if (courseCodes[i].equalsIgnoreCase(courseCode)) {
                return true;
            }
        }
        return false;
    }

    public boolean addGrade(String courseCode, String grade) {
        if (courseCode == null || grade == null || courseCode.trim().isEmpty()
                || grade.trim().isEmpty() || hasCourse(courseCode)
                || count == courseCodes.length) {
            return false;
        }
        courseCodes[count] = courseCode;
        grades[count] = grade;
        count++;
        return true;
    }

    public void removeLastGrade() {
        if (count > 0) {
            count--;
            courseCodes[count] = null;
            grades[count] = null;
        }
    }
}
