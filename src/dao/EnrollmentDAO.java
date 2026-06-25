package dao;

import database.DBConnection;
import models.Enrollment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {

    public void enrollStudent(Enrollment enrollment) {
        String sql = "INSERT INTO enrollments(student_id, course_id, status) VALUES(?, ?, ?) "
                   + "ON CONFLICT (student_id, course_id) DO UPDATE SET status = EXCLUDED.status";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, enrollment.getStudentId());
                ps.setInt(2, enrollment.getCourseId());
                ps.setString(3, enrollment.getStatus());
                ps.executeUpdate();
                System.out.println("Enrollment Successful");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStatus(String studentId, int courseId, String status) {
        String sql = "UPDATE enrollments SET status = ? WHERE student_id = ? AND course_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, status);
                ps.setString(2, studentId);
                ps.setInt(3, courseId);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isEnrolled(String studentId, int courseId) {
        String sql = "SELECT 1 FROM enrollments WHERE student_id = ? AND course_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return false;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, studentId);
                ps.setInt(2, courseId);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Integer> getEnrolledCourses(String studentId) {
        List<Integer> courses = new ArrayList<>();
        String sql = "SELECT course_id FROM enrollments WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return courses;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, studentId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        courses.add(rs.getInt("course_id"));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return courses;
    }
}