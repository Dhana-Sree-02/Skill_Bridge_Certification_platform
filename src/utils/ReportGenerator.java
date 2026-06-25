package utils;

import dao.CourseDAO;
import dao.StudentDAO;
import dao.CertificationDAO;

public class ReportGenerator {

    private StudentDAO studentDAO;
    private CourseDAO courseDAO;
    private CertificationDAO certificationDAO;

    public ReportGenerator() {
        studentDAO = new StudentDAO();
        courseDAO = new CourseDAO();
        certificationDAO = new CertificationDAO();
    }

    public void generateStudentReport() {
        System.out.println("\n===== STUDENT REPORT =====");
        studentDAO.getAllStudents().forEach(System.out::println);
    }

    public void generateCourseReport() {
        System.out.println("\n===== COURSE REPORT =====");
        courseDAO.getAllCourses().forEach(System.out::println);
    }

    public void generateSystemReport() {
        System.out.println("\n===== SKILLBRIDGE REPORT =====");
        System.out.println("Students Count : " + studentDAO.getAllStudents().size());
        System.out.println("Courses Count : " + courseDAO.getAllCourses().size());
        System.out.println("Certificates Generated Count : " + certificationDAO.getCertificates().size());
    }
}