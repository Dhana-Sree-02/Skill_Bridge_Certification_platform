package utils;

public class Constants {

    // Database Configuration
    public static final String DB_URL =
            "jdbc:postgresql://localhost:5432/skillbridge";

    public static final String DB_USER =
            "postgres";

    public static final String DB_PASSWORD =
            "postgres";

    // Application Name
    public static final String APP_NAME =
            "SKILLBRIDGE LEARNING MANAGEMENT SYSTEM";

    // Menu Messages
    public static final String MAIN_MENU =
            "\n========== SKILLBRIDGE ==========\n" +
            "1. View Students\n" +
            "2. View Courses\n" +
            "3. Enroll Student\n" +
            "4. View Assessments\n" +
            "5. Track Progress\n" +
            "6. Recommend Courses\n" +
            "7. Analytics\n" +
            "8. Generate Reports\n" +
            "9. Exit\n";

    // Success Messages
    public static final String STUDENT_ADDED =
            "Student Added Successfully";

    public static final String COURSE_ADDED =
            "Course Added Successfully";

    public static final String ENROLLMENT_SUCCESS =
            "Student Enrolled Successfully";

    public static final String REPORT_GENERATED =
            "Report Generated Successfully";

    // Error Messages
    public static final String INVALID_STUDENT =
            "Invalid Student ID";

    public static final String INVALID_COURSE =
            "Invalid Course ID";

    public static final String DATABASE_ERROR =
            "Database Connection Failed";

    // Skill Levels
    public static final String BEGINNER =
            "Beginner";

    public static final String INTERMEDIATE =
            "Intermediate";

    public static final String ADVANCED =
            "Advanced";

    // Course Levels
    public static final String JAVA =
            "Java Programming";

    public static final String DSA =
            "Data Structures";

    public static final String ALGORITHMS =
            "Algorithms";

    public static final String AI =
            "Artificial Intelligence";

    // Report Types
    public static final String STUDENT_REPORT =
            "Student Report";

    public static final String COURSE_REPORT =
            "Course Report";

    public static final String ANALYTICS_REPORT =
            "Analytics Report";

    // Table Names
    public static final String STUDENTS_TABLE =
            "students";

    public static final String COURSES_TABLE =
            "courses";

    public static final String ENROLLMENTS_TABLE =
            "enrollments";

    public static final String ASSESSMENTS_TABLE =
            "assessments";

    public static final String PROGRESS_TABLE =
            "progress";

    public static final String CERTIFICATIONS_TABLE =
            "certifications";

    private Constants() {
        // Prevent object creation
    }
}