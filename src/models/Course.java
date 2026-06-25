package models;

public class Course {

    private int courseId;
    private String courseName;
    private int duration;
    private String level;

    public Course(int courseId,
                  String courseName,
                  int duration,
                  String level) {

        this.courseId = courseId;
        this.courseName = courseName;
        this.duration = duration;
        this.level = level;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getDuration() {
        return duration;
    }

    public String getLevel() {
        return level;
    }

    @Override
    public String toString() {

        return courseId + " | "
                + courseName + " | "
                + duration + " Days | "
                + level;
    }
}