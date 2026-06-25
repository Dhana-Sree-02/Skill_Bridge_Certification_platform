package main;

import dao.AssessmentDAO;
import dao.CourseDAO;
import dao.EnrollmentDAO;
import dao.ProgressDAO;
import dao.StudentDAO;
import models.Course;
import models.Enrollment;
import models.Student;
import service.*;

import java.util.List;
import java.util.Scanner;

public class SkillBridgeApp {

    private static Scanner sc = new Scanner(System.in);
    private static AuthenticationService authService = new AuthenticationService();
    private static StudentDAO studentDAO = new StudentDAO();
    private static CourseDAO courseDAO = new CourseDAO();
    private static AssessmentDAO assessmentDAO = new AssessmentDAO();
    private static EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
    private static ProgressDAO progressDAO = new ProgressDAO();
    private static CourseManager courseManager = new CourseManager();
    private static StudentProfile studentProfile = new StudentProfile();
    private static LearningPathPlanner pathPlanner = new LearningPathPlanner();
    private static QuizService quizService = new QuizService();
    private static ProgressTracker progressTracker = new ProgressTracker();
    private static RecommendationEngineImpl recommendationEngine = new RecommendationEngineImpl();
    private static AnalyticsEngine analyticsEngine = new AnalyticsEngine();
    private static ReportService reportService = new ReportService();

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("    WELCOME TO SKILLBRIDGE LMS & CAREER PLATFORM ");
        System.out.println("=================================================");

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Login");
            System.out.println("2. Register Student");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            int mainChoice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (mainChoice) {
                case 1:
                    handleLogin();
                    break;
                case 2:
                    handleRegistration();
                    break;
                case 3:
                    System.out.println("Thank you for using SkillBridge. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please select 1, 2, or 3.");
            }
        }
    }

    private static void handleLogin() {
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();

        String role = authService.login(username, password);

        if (role == null) {
            System.out.println("Invalid credentials. Try again.");
            return;
        }

        System.out.println("\nLogin Successful! Role: " + role);

        if (role.equalsIgnoreCase("ADMIN")) {
            runAdminMenu();
        } else if (role.equalsIgnoreCase("STUDENT")) {
            // Find Student Profile linked to this username
            Student student = studentDAO.getStudentByUsername(username);
            if (student == null) {
                System.out.println("Warning: No student profile found associated with this user account.");
                // Create a temporary student record so they can use the app
                String tempId = "S" + (100 + (int)(Math.random() * 900));
                System.out.println("Creating automatic profile ID: " + tempId);
                studentDAO.addStudent(tempId, username, username + "@skillbridge.com", "Beginner", username);
                student = studentDAO.getStudentByUsername(username);
            }
            runStudentMenu(student);
        }
    }

    private static void handleRegistration() {
        System.out.print("Desired Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();
        System.out.print("Student ID (e.g. S103): ");
        String studentId = sc.nextLine().trim();
        System.out.print("Full Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        System.out.println("Select Skill Level:");
        System.out.println("1. Beginner\n2. Intermediate\n3. Advanced");
        System.out.print("Choice: ");
        int skillChoice = sc.nextInt();
        sc.nextLine(); // Consume newline
        String skillLevel = "Beginner";
        if (skillChoice == 2) skillLevel = "Intermediate";
        else if (skillChoice == 3) skillLevel = "Advanced";

        boolean success = authService.registerStudent(username, password, studentId, name, email, skillLevel);
        if (success) {
            System.out.println("Student registration and user profile created successfully!");
            // Reload cached student profiles
            studentProfile = new StudentProfile();
        } else {
            System.out.println("Registration failed. Username may already exist.");
        }
    }

    private static void runAdminMenu() {
        while (true) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Add Student Profile");
            System.out.println("4. View Student Profiles");
            System.out.println("5. View Student Progress Tracker");
            System.out.println("6. Analytics Dashboard");
            System.out.println("7. Generate Platform Reports");
            System.out.println("8. Logout");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Course Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Duration (in hours): ");
                    int duration = sc.nextInt();
                    sc.nextLine(); // Consume
                    System.out.println("Course Level:\n1. Beginner\n2. Intermediate\n3. Advanced");
                    System.out.print("Choice: ");
                    int lvlChoice = sc.nextInt();
                    sc.nextLine(); // Consume
                    String level = "Beginner";
                    if (lvlChoice == 2) level = "Intermediate";
                    else if (lvlChoice == 3) level = "Advanced";

                    int courseId = courseDAO.addCourse(name, duration, level);
                    if (courseId != -1) {
                        System.out.println("Course added successfully with ID: " + courseId);
                        System.out.print("Would you like to add a quiz for this course? (yes/no): ");
                        String addQuizChoice = sc.nextLine().trim();
                        if (addQuizChoice.equalsIgnoreCase("yes") || addQuizChoice.equalsIgnoreCase("y")) {
                            System.out.print("Quiz Title: ");
                            String quizTitle = sc.nextLine().trim();
                            System.out.print("Max Marks (e.g. 100): ");
                            int maxMarks = sc.nextInt();
                            sc.nextLine(); // consume newline
                            
                            int assessmentId = assessmentDAO.addAssessment(courseId, quizTitle, maxMarks);
                            if (assessmentId != -1) {
                                System.out.print("How many questions would you like to add? ");
                                int numQuestions = sc.nextInt();
                                sc.nextLine(); // consume newline
                                
                                for (int i = 1; i <= numQuestions; i++) {
                                    System.out.println("\n--- Question " + i + " ---");
                                    System.out.print("Question Text: ");
                                    String qText = sc.nextLine().trim();
                                    System.out.print("Option 1: ");
                                    String opt1 = sc.nextLine().trim();
                                    System.out.print("Option 2: ");
                                    String opt2 = sc.nextLine().trim();
                                    System.out.print("Option 3: ");
                                    String opt3 = sc.nextLine().trim();
                                    System.out.print("Option 4: ");
                                    String opt4 = sc.nextLine().trim();
                                    System.out.print("Correct Option (1-4): ");
                                    int correctAns = sc.nextInt();
                                    sc.nextLine(); // consume newline
                                    
                                    assessmentDAO.addQuestion(assessmentId, qText, opt1, opt2, opt3, opt4, correctAns);
                                }
                                System.out.println("Quiz questions added successfully!");
                            } else {
                                System.out.println("Failed to create assessment/quiz.");
                            }
                        }
                    } else {
                        System.out.println("Failed to add course.");
                    }
                    // Reload AVL Tree and learning paths
                    courseManager = new CourseManager();
                    pathPlanner = new LearningPathPlanner();
                    break;

                case 2:
                    System.out.println("\n--- Course Directory ---");
                    courseManager.displayCourses();
                    break;

                case 3:
                    System.out.print("Student ID: ");
                    String sid = sc.nextLine().trim();
                    System.out.print("Student Name: ");
                    String sname = sc.nextLine().trim();
                    System.out.print("Email Address: ");
                    String semail = sc.nextLine().trim();
                    System.out.println("Skill Level:\n1. Beginner\n2. Intermediate\n3. Advanced");
                    System.out.print("Choice: ");
                    int scChoice = sc.nextInt();
                    sc.nextLine();
                    String slevel = "Beginner";
                    if (scChoice == 2) slevel = "Intermediate";
                    else if (scChoice == 3) slevel = "Advanced";

                    // Create user profile too
                    String susername = sid.toLowerCase() + "_user";
                    boolean userCreated = authService.register(susername, "student123");
                    if (userCreated) {
                        studentDAO.addStudent(sid, sname, semail, slevel, susername);
                        System.out.println("Student record added successfully with default username: " + susername);
                        studentProfile = new StudentProfile();
                    } else {
                        System.out.println("Failed to create student. User account already exists.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- Registered Student Records (In Memory B-Tree Index) ---");
                    studentProfile.displayStudents();
                    break;

                case 5:
                    System.out.println("\n--- Student Enrollment Progress ---");
                    List<Student> students = studentDAO.getAllStudents();
                    List<Course> courses = courseDAO.getAllCourses();
                    for (Student s : students) {
                        System.out.println("Student: " + s.getName() + " (" + s.getStudentId() + ")");
                        for (Course c : courses) {
                            double progress = progressDAO.getProgress(s.getStudentId(), c.getCourseId());
                            if (progress > 0) {
                                System.out.println("  - " + c.getCourseName() + ": " + progress + "%");
                            }
                        }
                    }
                    break;

                case 6:
                    analyticsEngine.displayDashboard();
                    break;

                case 7:
                    System.out.println("Generating file reports...");
                    reportService.generateStudentReport();
                    reportService.generateCourseReport();
                    reportService.generateProgressReport();
                    reportService.generateAnalyticsReport();
                    System.out.println("All reports generated successfully in the 'reports/' directory.");
                    break;

                case 8:
                    System.out.println("Logged out successfully.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void runStudentMenu(Student student) {
        while (true) {
            System.out.println("\n===== STUDENT MENU (" + student.getName() + " - " + student.getStudentId() + ") =====");
            System.out.println("1. View Courses (AVL Tree Course Search)");
            System.out.println("2. View Recommended Courses (Dijkstra Optimization)");
            System.out.println("3. Enroll in Course");
            System.out.println("4. View Course Learning Path Sequence (Graph BFS/DFS)");
            System.out.println("5. Take Assessment Quiz");
            System.out.println("6. Track Course Progress");
            System.out.println("7. View Analytics Dashboard");
            System.out.println("8. Logout");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.println("\n--- All Available Courses ---");
                    courseManager.displayCourses();
                    System.out.print("\nDo you want to search for a specific course by ID? (y/n): ");
                    String searchChoice = sc.nextLine().trim().toLowerCase();
                    if (searchChoice.equals("y") || searchChoice.equals("yes")) {
                        System.out.print("Enter Course ID to search: ");
                        int cid = sc.nextInt();
                        sc.nextLine();
                        Course course = courseManager.searchCourse(cid);
                        if (course == null) {
                            System.out.println("Course with ID " + cid + " not found.");
                        } else {
                            System.out.println("Course Found: " + course);
                        }
                    }
                    break;

                case 2:
                    recommendationEngine.displayRecommendations(student);
                    break;

                case 3:
                    System.out.println("\n--- Enroll in a Course ---");
                    List<Course> list = courseDAO.getAllCourses();
                    for (Course c : list) {
                        System.out.println(c.getCourseId() + ". " + c.getCourseName());
                    }
                    System.out.print("Enter Course ID to enroll: ");
                    int enrollId = sc.nextInt();
                    sc.nextLine();

                    // Check prerequisites
                    List<Integer> prereqs = courseDAO.getPrerequisites(enrollId);
                    boolean prereqsMet = true;
                    for (int pid : prereqs) {
                        double progress = progressDAO.getProgress(student.getStudentId(), pid);
                        if (progress < 100.0) {
                            prereqsMet = false;
                            Course preCourse = courseManager.searchCourse(pid);
                            System.out.println("Prerequisite not met: Must complete '" 
                                + (preCourse != null ? preCourse.getCourseName() : ("Course " + pid)) 
                                + "' (100% progress) first.");
                        }
                    }

                    if (prereqsMet) {
                        Enrollment e = new Enrollment(0, student.getStudentId(), enrollId, "ENROLLED");
                        enrollmentDAO.enrollStudent(e);
                        // Save initial 0% progress
                        progressDAO.updateProgress(student.getStudentId(), enrollId, 0.0);
                    }
                    break;

                case 4:
                    System.out.print("Enter Course ID to view prerequisite path: ");
                    int startId = sc.nextInt();
                    sc.nextLine();
                    pathPlanner.showPath(startId);
                    break;

                case 5:
                    System.out.println("\n--- Take Assessment Quiz ---");
                    List<Integer> enrolledIds = enrollmentDAO.getEnrolledCourses(student.getStudentId());
                    if (enrolledIds.isEmpty()) {
                        System.out.println("You are not enrolled in any courses. Please enroll first.");
                        break;
                    }
                    for (int eid : enrolledIds) {
                        Course ec = courseManager.searchCourse(eid);
                        if (ec != null) {
                            System.out.println(eid + ". " + ec.getCourseName());
                        }
                    }
                    System.out.print("Select Course ID: ");
                    int selectedCourseId = sc.nextInt();
                    sc.nextLine();

                    if (!enrolledIds.contains(selectedCourseId)) {
                        System.out.println("You are not enrolled in this course.");
                        break;
                    }

                    // Conduct quiz
                    double quizScorePercent = quizService.conductQuiz(sc, student.getStudentId(), selectedCourseId);

                    // Track progress using Fenwick Tree
                    Course currentCourse = courseManager.searchCourse(selectedCourseId);
                    String courseName = currentCourse != null ? currentCourse.getCourseName() : "Unknown Course";
                    progressTracker.trackProgress(student.getStudentId(), student.getName(), selectedCourseId, courseName, quizScorePercent);
                    break;

                case 6:
                    System.out.println("\n--- Your Progress Tracker ---");
                    List<Integer> myCourses = enrollmentDAO.getEnrolledCourses(student.getStudentId());
                    if (myCourses.isEmpty()) {
                        System.out.println("You are not enrolled in any courses.");
                    } else {
                        for (int eid : myCourses) {
                            Course ec = courseManager.searchCourse(eid);
                            double prog = progressDAO.getProgress(student.getStudentId(), eid);
                            if (ec != null) {
                                System.out.println("- " + ec.getCourseName() + ": " + prog + "% completion");
                            }
                        }
                    }
                    break;

                case 7:
                    analyticsEngine.displayStudentDashboard(student.getStudentId(), student.getName());
                    break;

                case 8:
                    System.out.println("Logged out successfully.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}