package service;

import dao.CourseDAO;
import dao.EnrollmentDAO;
import dao.RecommendationDAO;
import dsa.Dijkstra;
import interfaces.RecommendationEngine;
import models.Course;
import models.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RecommendationEngineImpl implements RecommendationEngine {

    private CourseDAO courseDAO;
    private EnrollmentDAO enrollmentDAO;
    private RecommendationDAO recommendationDAO;

    public RecommendationEngineImpl() {
        courseDAO = new CourseDAO();
        enrollmentDAO = new EnrollmentDAO();
        recommendationDAO = new RecommendationDAO();
    }

    @Override
    public List<Course> recommendCourses(Student student) {
        List<Course> recommendations = new ArrayList<>();
        List<Course> allCourses = courseDAO.getAllCourses();

        // Map course IDs to Course objects for easy retrieval
        Map<Integer, Course> courseMap = new HashMap<>();
        for (Course c : allCourses) {
            courseMap.put(c.getCourseId(), c);
        }

        // Get courses enrolled/completed by student
        List<Integer> enrolledIds = enrollmentDAO.getEnrolledCourses(student.getStudentId());

        // Find student's current progress vertex
        // We look for their highest enrolled course or start at 1
        int currentVertex = 1; 
        for (int eid : enrolledIds) {
            if (eid > currentVertex) {
                currentVertex = eid;
            }
        }

        // We run Dijkstra on a course network of 6 nodes (since course IDs are 1 to 5)
        // Nodes represent courses: 1=Java, 2=OOP, 3=DSA, 4=Algorithms, 5=AI
        // Edge weights represent course transition difficulty (lower is easier/better path)
        Dijkstra dijkstra = new Dijkstra(6);
        dijkstra.addEdge(1, 3, 2); // Java -> DSA (weight 2)
        dijkstra.addEdge(2, 3, 3); // OOP -> DSA (weight 3)
        dijkstra.addEdge(3, 4, 3); // DSA -> Algorithms (weight 3)
        dijkstra.addEdge(4, 5, 4); // Algorithms -> AI (weight 4)

        // Find shortest path from current course to the target advanced course (Course 5: AI)
        List<Integer> path = dijkstra.getPath(currentVertex, 5);

        // Recommend courses in the path that the student is not yet enrolled in
        for (int courseId : path) {
            if (!enrolledIds.contains(courseId)) {
                Course recCourse = courseMap.get(courseId);
                if (recCourse != null) {
                    recommendations.add(recCourse);
                    // Save to PostgreSQL database
                    recommendationDAO.saveRecommendation(
                            student.getStudentId(),
                            courseId,
                            "Path-Based (Dijkstra)"
                    );
                }
            }
        }

        // Fallback: If they completed everything or path is empty, recommend beginner courses they haven't taken
        if (recommendations.isEmpty()) {
            for (Course c : allCourses) {
                if (!enrolledIds.contains(c.getCourseId())) {
                    recommendations.add(c);
                    recommendationDAO.saveRecommendation(
                            student.getStudentId(),
                            c.getCourseId(),
                            "Skill-Level Matching"
                    );
                }
            }
        }

        return recommendations;
    }

    @Override
    public void displayRecommendations(Student student) {
        System.out.println("\n--- Recommended Courses (Computed via Dijkstra Shortest-Path Graph) ---");
        List<Course> recommendations = recommendCourses(student);
        if (recommendations.isEmpty()) {
            System.out.println("You are already enrolled in all available courses!");
        } else {
            for (Course c : recommendations) {
                System.out.println("- " + c.getCourseName() + " (Level: " + c.getLevel() + ", Duration: " + c.getDuration() + " Hours)");
            }
        }
    }
}