package models;

public class Student {

    private String studentId;
    private String name;
    private String email;
    private String skillLevel;

    public Student(String studentId,
                   String name,
                   String email,
                   String skillLevel) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.skillLevel = skillLevel;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public String getSkillLevel() {
        return skillLevel;
    }

    @Override
    public String toString() {

        return studentId + " | "
                + name + " | "
                + email + " | "
                + skillLevel;
    }
}