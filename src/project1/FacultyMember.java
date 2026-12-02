package project1;

public abstract class FacultyMember {
    public abstract void completeAdvisingForm(AdvisingRecord record); 
    private String facultyID; 
    private String name; 
    private String department; 
    private String email; 
    private int advisingHours;
    public FacultyMember(String facultyID, String name, String department, String email, int advisingHours) {
        this.facultyID = facultyID;
        this.name = name;
        this.department = department;
        this.email = email;
        this.advisingHours = advisingHours;
    } 
public String getFacultyID() {
        return facultyID;
    }
    public void setFacultyID(String facultyID) {
        this.facultyID = facultyID;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getAdvisingHours() {
        return advisingHours;
    }
    public void setAdvisingHours(int advisingHours) {
        this.advisingHours = advisingHours;
    }
    public void adviseStudent(Student student, int requestedHours) {
        if (isAvailableForAdvising(requestedHours)) {
            advisingHours -= requestedHours;
            System.out.println("Advising session completed for " + student.getName() + ". Remaining advising hours: " + advisingHours);
        } else {
            System.out.println("Advising session is not available for " + student.getName() + ". Requested: " + requestedHours + ", Times Available: " + advisingHours);
        }
    }
public boolean isAvailableForAdvising(int requestedHours) {
        return requestedHours <= advisingHours;
    }
@Override 
public String toString() {
return "FacultyMember[" + name + "], facultyID=" + facultyID  + ", department=" + department + ", email='" + email + ", advisingHours=" + advisingHours + ']';
    }
}