package models;

public class Progress {

    private int progressId;
    private String studentId;
    private int courseId;
    private int score;
    private int completionPercentage;

    public Progress(int progressId,
                    String studentId,
                    int courseId,
                    int score,
                    int completionPercentage) {

        this.progressId = progressId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.score = score;
        this.completionPercentage = completionPercentage;
    }

    public int getProgressId() {
        return progressId;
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

    public int getCompletionPercentage() {
        return completionPercentage;
    }
}