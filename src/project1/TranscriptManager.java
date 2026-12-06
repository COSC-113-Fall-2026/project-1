package project1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TranscriptManager {
    private Transcript[] transcripts = new Transcript[100];
    private int count = 0;
    private String filename;

    public TranscriptManager(String filename) {
        this.filename = filename;
        loadTranscripts();
    }

    public Transcript findTranscript(String studentId) {
        for (int i = 0; i < count; i++) {
            if (transcripts[i].getStudentId().equalsIgnoreCase(studentId)) {
                return transcripts[i];
            }
        }
        return null;
    }

   
    public boolean addGrade(String studentId, String courseCode, String grade,
                            StudentManager students, CourseManager courses) {
        if (students.findStudent(studentId) == null
                || courses.findCourse(courseCode) == null
                || grade == null || grade.trim().isEmpty()
                || grade.contains("|") || grade.contains("\n")) {
            System.out.println("Invalid student, course or grade.");
            return false;
        }

        Transcript transcript = findTranscript(studentId);
        boolean newTranscript = false;
        if (transcript == null) {
            if (count == transcripts.length) {
                System.out.println("Transcript list is full.");
                return false;
            }
            transcript = new Transcript(studentId);
            transcripts[count] = transcript;
            count++;
            newTranscript = true;
        }
        if (!transcript.addGrade(courseCode, grade)) {
            System.out.println("Course is already recorded or transcript is full.");
            if (newTranscript) {
                count--;
                transcripts[count] = null;
            }
            return false;
        }
        if (!saveTranscripts()) {
            transcript.removeLastGrade();
            if (newTranscript) {
                count--;
                transcripts[count] = null;
            }
            return false;
        }
        return true;
    }


    public void showTranscript(String studentId, String facultyId,
                               AdvisorManager advisors, StudentManager students) {
        RegisteredStudent student = students.findStudent(studentId);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        if (!advisors.isAssignedTo(studentId, facultyId)) {
            System.out.println("Access denied. This student is not your advisee.");
            return;
        }
        Transcript transcript = findTranscript(studentId);
        System.out.println("Transcript for " + student.getName() + " (" + studentId + ")");
        if (transcript == null || transcript.getCount() == 0) {
            System.out.println("No grades found.");
            return;
        }
        for (int i = 0; i < transcript.getCount(); i++) {
            System.out.println(transcript.getCourseCode(i) + " - "
                    + transcript.getGrade(i));
        }
    }

    public void loadTranscripts() {
        count = 0;
        try {
            Scanner input = new Scanner(new File(filename));
            while (input.hasNextLine()) {
                String line = input.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length != 3 || parts[0].trim().isEmpty()
                        || parts[1].trim().isEmpty() || parts[2].trim().isEmpty()) {
                    System.out.println("Skipping invalid transcript line.");
                    continue;
                }
                Transcript transcript = findTranscript(parts[0]);
                if (transcript == null) {
                    if (count == transcripts.length) {
                        System.out.println("Transcript list is full.");
                        break;
                    }
                    transcript = new Transcript(parts[0]);
                    transcripts[count] = transcript;
                    count++;
                }
                if (!transcript.addGrade(parts[1], parts[2])) {
                    System.out.println("Skipping duplicate or full transcript record.");
                }
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("Transcript file not found: " + filename);
        }
    }

    public boolean saveTranscripts() {
        try {
            FileWriter writer = new FileWriter(filename);
            for (int i = 0; i < count; i++) {
                for (int j = 0; j < transcripts[i].getCount(); j++) {
                    writer.write(transcripts[i].getStudentId() + "|"
                            + transcripts[i].getCourseCode(j) + "|"
                            + transcripts[i].getGrade(j) + "\n");
                }
            }
            writer.close();
            return true;
        } catch (IOException e) {
            System.out.println("Error saving transcripts.");
            return false;
        }
    }
}
