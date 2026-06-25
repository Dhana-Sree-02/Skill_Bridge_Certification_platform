package service;

import dao.CourseDAO;
import dsa.AVLTree;
import models.Course;

import java.util.List;

public class CourseManager {

    private CourseDAO courseDAO;
    private AVLTree avlTree;

    public CourseManager() {
        courseDAO = new CourseDAO();
        avlTree = new AVLTree();
        loadCourses();
    }

    public void loadCourses() {
        List<Course> courses = courseDAO.getAllCourses();
        for (Course course : courses) {
            avlTree.add(course);
        }
    }

    public Course searchCourse(int courseId) {
        return avlTree.search(courseId);
    }

    public void displayCourses() {
        courseDAO.getAllCourses().forEach(System.out::println);
    }
}