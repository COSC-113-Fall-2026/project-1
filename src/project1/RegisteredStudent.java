package project1;
public class RegisteredStudent extends Student {
    private FacultyMember advisor;
    public RegisteredStudent(String id, String name, String major, int semester) {
        super(id, name, major, semester);
    }
    @Override
    public void assignAdvisor(FacultyMember advisor) {
        this.advisor = advisor;
    }
    public FacultyMember getAdvisor() {
        return advisor;
    }
    @Override
    public Student[] getAdvisees() {
        return new Student[0];
    }
    public String toFileLine() {
        return getId() + "|" + getName() + "|"
                + getMajor() + "|" + getCurrentSemester();
    }
    @Override
    public String toString() {
        return "ID: " + getId()
                + ", Name: " + getName()
                + ", Major: " + getMajor()
                + ", Semester: " + getCurrentSemester();
    }
}
