package service;

import database.DBConnection;
import dsa.SegmentTree;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AnalyticsEngine {

    public void displayDashboard() {
        int studentCount = 0;
        int courseCount = 0;
        int certificateCount = 0;
        List<Double> progressList = new ArrayList<>();
        List<String> courseEnrollmentList = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;

            // 1. Total Students
            String sqlStudents = "SELECT COUNT(*) AS cnt FROM students";
            try (PreparedStatement ps = con.prepareStatement(sqlStudents);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) studentCount = rs.getInt("cnt");
            }

            // 2. Total Courses
            String sqlCourses = "SELECT COUNT(*) AS cnt FROM courses";
            try (PreparedStatement ps = con.prepareStatement(sqlCourses);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) courseCount = rs.getInt("cnt");
            }

            // 3. Certificates Issued
            String sqlCertificates = "SELECT COUNT(*) AS cnt FROM certificates";
            try (PreparedStatement ps = con.prepareStatement(sqlCertificates);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) certificateCount = rs.getInt("cnt");
            }

            // 4. Fetch Progress percentages
            String sqlProgress = "SELECT progress_percentage FROM progress";
            try (PreparedStatement ps = con.prepareStatement(sqlProgress);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    progressList.add(rs.getDouble("progress_percentage"));
                }
            }

            // 5. Course enrollment counts
            String sqlCourseEnrollments = "SELECT c.course_name, COUNT(e.student_id) AS enrolled_count "
                                        + "FROM courses c LEFT JOIN enrollments e ON c.course_id = e.course_id "
                                        + "GROUP BY c.course_id, c.course_name "
                                        + "ORDER BY enrolled_count DESC, c.course_name ASC";
            try (PreparedStatement ps = con.prepareStatement(sqlCourseEnrollments);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    courseEnrollmentList.add(rs.getString("course_name") + ": " + rs.getInt("enrolled_count") + " members");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Convert list to array for Segment Tree construction
        double[] progresses = new double[progressList.size()];
        for (int i = 0; i < progressList.size(); i++) {
            progresses[i] = progressList.get(i);
        }

        // Build Segment Tree
        SegmentTree segmentTree = new SegmentTree(progresses);

        double totalProgressSum = segmentTree.getTotalSum();
        double maxProgress = segmentTree.getMax();
        double avgProgress = progresses.length > 0 ? (totalProgressSum / progresses.length) : 0.0;

        System.out.println("\n========== GLOBAL SYSTEM ANALYTICS ==========");
        System.out.println("Total Registered Students : " + studentCount);
        System.out.println("Total Offered Courses     : " + courseCount);
        System.out.println("Certificates Issued       : " + certificateCount);
        System.out.println("Average Course Progress   : " + String.format("%.2f", avgProgress) + "% (Calculated via Segment Tree)");
        System.out.println("Max Course Progress       : " + String.format("%.2f", maxProgress) + "% (Calculated via Segment Tree)");
        System.out.println("\n--- Members Joined per Course ---");
        for (String entry : courseEnrollmentList) {
            System.out.println("- " + entry);
        }
        System.out.println("=========================================");
    }

    public void displayStudentDashboard(String studentId, String studentName) {
        int registeredCoursesCount = 0;
        int completedCoursesCount = 0;
        List<Double> progressList = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;

            // 1. Registered Courses Count
            String sqlRegistered = "SELECT COUNT(*) AS cnt FROM enrollments WHERE student_id = ?";
            try (PreparedStatement ps = con.prepareStatement(sqlRegistered)) {
                ps.setString(1, studentId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) registeredCoursesCount = rs.getInt("cnt");
                }
            }

            // 2. Completed Courses Count (where status is COMPLETED)
            String sqlCompleted = "SELECT COUNT(*) AS cnt FROM enrollments WHERE student_id = ? AND status = 'COMPLETED'";
            try (PreparedStatement ps = con.prepareStatement(sqlCompleted)) {
                ps.setString(1, studentId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) completedCoursesCount = rs.getInt("cnt");
                }
            }

            // 3. Fetch progress percentages for student
            String sqlProgress = "SELECT progress_percentage FROM progress WHERE student_id = ?";
            try (PreparedStatement ps = con.prepareStatement(sqlProgress)) {
                ps.setString(1, studentId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        progressList.add(rs.getDouble("progress_percentage"));
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Convert list to array for Segment Tree construction
        double[] progresses = new double[progressList.size()];
        for (int i = 0; i < progressList.size(); i++) {
            progresses[i] = progressList.get(i);
        }

        // Build Segment Tree over student's course progresses
        SegmentTree segmentTree = new SegmentTree(progresses);

        double totalProgressSum = segmentTree.getTotalSum();
        double maxProgress = segmentTree.getMax();
        double avgProgress = progresses.length > 0 ? (totalProgressSum / progresses.length) : 0.0;

        System.out.println("\n========== PERSONAL ANALYTICS DASHBOARD ==========");
        System.out.println("Student Name            : " + studentName + " (" + studentId + ")");
        System.out.println("Courses Registered      : " + registeredCoursesCount);
        System.out.println("Courses Completed       : " + completedCoursesCount);
        System.out.println("Your Average Progress   : " + String.format("%.2f", avgProgress) + "% (Calculated via Segment Tree)");
        System.out.println("Your Highest Progress   : " + String.format("%.2f", maxProgress) + "% (Calculated via Segment Tree)");
        System.out.println("=================================================");
    }

    public void analyzeScores() {
        System.out.println("Running Scores Sorting Analytics...");
    }

    public void rankStudents() {
        System.out.println("Running Student Rankings Analytics...");
    }
}