package project1;

public class FacultyAdvisor extends FacultyMember {

    public FacultyAdvisor(String facultyID, String name, String department,
                          String email, int advisingHours) {
        super(facultyID, name, department, email, advisingHours);
    }

    @Override
    public void completeAdvisingForm(AdvisingRecord record) {
        if (record != null && getFacultyID().equalsIgnoreCase(record.getFacultyID())) {
            System.out.println("Advising form completed by " + getName()
                    + " for student " + record.getStudentID() + ".");
        } else {
            System.out.println("This faculty member cannot complete that advising form.");
        }
    }
}
