package models;

public class QuizResult {

    private String studentId;
    private int courseId;

    private int score;
    private double percentage;

    public QuizResult(String studentId,
                      int courseId,
                      int score,
                      double percentage) {

        this.studentId = studentId;
        this.courseId = courseId;
        this.score = score;
        this.percentage = percentage;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public int getScore() {
        return score;
    }

    public double getPercentage() {
        return percentage;
    }
}