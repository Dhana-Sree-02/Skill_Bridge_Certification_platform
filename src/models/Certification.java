package models;

import java.time.LocalDate;

public class Certification {

    private int certificateId;
    private String studentId;
    private int courseId;
    private LocalDate issueDate;

    public Certification(int certificateId,
                         String studentId,
                         int courseId,
                         LocalDate issueDate) {

        this.certificateId = certificateId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.issueDate = issueDate;
    }

    public int getCertificateId() {
        return certificateId;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }
}