package project1;
public class FacultyProfile {
    private String id;
    private String name;
    private String department;
    private String email;
    private String officeHours;

    public FacultyProfile(String id, String name, String department,
                          String email, String officeHours) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
        this.officeHours = officeHours;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }
    public String getOfficeHours() { return officeHours; }

    public String toFileLine() {
        return id + "|" + name + "|" + department + "|"
                + email + "|" + officeHours;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name
                + ", Department: " + department
                + ", Email: " + email
                + ", Office hours: " + officeHours;
    }
}
