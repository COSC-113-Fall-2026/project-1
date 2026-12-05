package project1;

public class AdvisingRecord {
    private String studentID;
    private String facultyID;
    private String advisingDate;
    private String advisingNotes;
    private String approvedCourses;
    private String alternateCourses;
    public AdvisingRecord(String studentID, String facultyID, String advisingDate, String advisingNotes) {
        this.studentID = studentID;
        this.facultyID = facultyID;
        this.advisingDate = advisingDate;
        this.advisingNotes = advisingNotes;
    }
    public String getStudentID() {
        return studentID;
}
     public void setStudentID(String studentID) {
        this.studentID = studentID; } 
        public String getFacultyID() {
        return facultyID;
    }
    public void setFacultyID(String facultyID) {
        this.facultyID = facultyID;
    }
    public String getAdvisingDate() {
        return advisingDate;
    }
    public void setAdvisingDate(String advisingDate) {
        this.advisingDate = advisingDate;
    }
    public String getAdvisingNotes() {
        return advisingNotes;
    }
    public void setAdvisingNotes(String advisingNotes) {
        this.advisingNotes = advisingNotes;
    }
    
    public String getApprovedCourses() {
       return approvedCourses;
    }

    public void setApprovedCourses(String approvedCourses) {
        this.approvedCourses = approvedCourses;
    }

    public String getAlternateCourses() {
       return alternateCourses;
}

    public void setAlternateCourses(String alternateCourses) {
       this.alternateCourses = alternateCourses;
    }
}
