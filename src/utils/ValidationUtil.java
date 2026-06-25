package utils;

public class ValidationUtil {

    public static boolean isValidStudentId(
            String studentId) {

        return studentId != null
                &&
                studentId.matches("S\\d{3}");
    }

    public static boolean isValidEmail(
            String email) {

        return email != null
                &&
                email.matches(
                        "^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public static boolean isValidCourseId(
            int courseId) {

        return courseId > 0;
    }
}