package models;

public class Assessment {

    private int assessmentId;
    private int courseId;
    private String title;
    private int maxMarks;

    public Assessment(int assessmentId,
                      int courseId,
                      String title,
                      int maxMarks) {

        this.assessmentId = assessmentId;
        this.courseId = courseId;
        this.title = title;
        this.maxMarks = maxMarks;
    }

    public int getAssessmentId() {
        return assessmentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public int getMaxMarks() {
        return maxMarks;
    }
}