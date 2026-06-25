package service;

import dao.CourseDAO;
import dsa.Graph;
import exceptions.PrerequisiteCycleException;
import models.Course;

import java.util.List;

public class LearningPathPlanner {

    private Graph graph;
    private CourseDAO courseDAO;

    public LearningPathPlanner() {
        graph = new Graph();
        courseDAO = new CourseDAO();
        loadPrerequisites();
    }

    public void loadPrerequisites() {
        graph.clear();
        List<Course> courses = courseDAO.getAllCourses();
        for (Course c : courses) {
            List<Integer> prereqs = courseDAO.getPrerequisites(c.getCourseId());
            for (int prereqId : prereqs) {
                try {
                    // Prerequisite course must be completed before taking the course
                    // So prerequisite -> course
                    graph.addEdge(prereqId, c.getCourseId());
                } catch (PrerequisiteCycleException e) {
                    System.out.println("Error: Prerequisite cycle detected in database configuration: " + e.getMessage());
                }
            }
        }
    }

    public void showPath(int startCourseId) {
        System.out.println("\n--- Learning Path Course Sequence (BFS Traversal starting from Course " + startCourseId + ") ---");
        List<Integer> pathBfs = graph.bfs(startCourseId);
        displayPath(pathBfs);

        System.out.println("\n--- Alternative Sequence (DFS Traversal starting from Course " + startCourseId + ") ---");
        List<Integer> pathDfs = graph.dfs(startCourseId);
        displayPath(pathDfs);
    }

    private void displayPath(List<Integer> path) {
        List<Course> allCourses = courseDAO.getAllCourses();
        for (int i = 0; i < path.size(); i++) {
            int cid = path.get(i);
            Course matchingCourse = allCourses.stream()
                    .filter(c -> c.getCourseId() == cid)
                    .findFirst()
                    .orElse(null);

            if (matchingCourse != null) {
                System.out.print(matchingCourse.getCourseName());
                if (i < path.size() - 1) {
                    System.out.print(" -> ");
                }
            }
        }
        System.out.println();
    }

    public void buildLearningPath() {
        loadPrerequisites();
    }

    public void showPath() {
        showPath(1); // Default path starting from Course 1
    }
}