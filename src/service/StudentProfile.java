package service;

import dao.StudentDAO;
import dsa.BTree;
import models.Student;

import java.util.List;

public class StudentProfile {

    private StudentDAO studentDAO;
    private BTree<String, Student> bTree;

    public StudentProfile() {
        studentDAO = new StudentDAO();
        bTree = new BTree<>();
        loadStudents();
    }

    public void loadStudents() {
        List<Student> students = studentDAO.getAllStudents();
        for (Student s : students) {
            bTree.insert(s.getStudentId(), s);
        }
    }

    public Student getStudent(String studentId) {
        return bTree.search(studentId);
    }

    public void displayStudents() {
        bTree.values().forEach(System.out::println);
    }
}