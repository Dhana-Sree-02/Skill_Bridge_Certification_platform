package models;

public class Recommendation {

    private String studentId;
    private int recommendedCourseId;
    private String recommendationType;

    public Recommendation(String studentId,
                          int recommendedCourseId,
                          String recommendationType) {

        this.studentId = studentId;
        this.recommendedCourseId = recommendedCourseId;
        this.recommendationType = recommendationType;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getRecommendedCourseId() {
        return recommendedCourseId;
    }

    public String getRecommendationType() {
        return recommendationType;
    }
}