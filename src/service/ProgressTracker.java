package service;

import dao.ProgressDAO;
import dao.EnrollmentDAO;
import dsa.FenwickTree;

public class ProgressTracker {

    private ProgressDAO progressDAO;
    private EnrollmentDAO enrollmentDAO;

    public ProgressTracker() {
        progressDAO = new ProgressDAO();
        enrollmentDAO = new EnrollmentDAO();
    }

    public void trackProgress(String studentId, String studentName, int courseId, String courseName, double quizPercentage) {
        // We use a 2-node Fenwick Tree to calculate total progress
        // Milestone 1: Course Enrollment & Material Access (fixed 50%)
        // Milestone 2: Quiz Performance (scales up to 50% based on quiz score)
        FenwickTree ft = new FenwickTree(2);
        ft.update(1, 50.0);
        ft.update(2, quizPercentage * 0.5);

        double totalProgress = ft.query(2);

        // Update database progress
        progressDAO.updateProgress(studentId, courseId, totalProgress);

        System.out.println("\nProgress calculated using Fenwick Tree: " + totalProgress + "%");

        if (totalProgress >= 100.0) {
            System.out.println("Congratulations! Course completed at 100%!");
            CertificateGenerator generator = new CertificateGenerator();
            generator.generateCertificate(studentId, studentName, courseName, courseId);
            // Mark enrollment as COMPLETED
            enrollmentDAO.updateStatus(studentId, courseId, "COMPLETED");
        }
    }
}