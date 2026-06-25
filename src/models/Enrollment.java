package models;

public class Enrollment {

    private int enrollmentId;
    private String studentId;
    private int courseId;
    private String status;

    public Enrollment(int enrollmentId,
                      String studentId,
                      int courseId,
                      String status) {

        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.status = status;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getStatus() {
        return status;
    }
}