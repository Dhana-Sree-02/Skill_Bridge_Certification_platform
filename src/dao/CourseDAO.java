package dao;

import database.DBConnection;
import models.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return courses;
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    courses.add(new Course(
                            rs.getInt("course_id"),
                            rs.getString("course_name"),
                            rs.getInt("duration"),
                            rs.getString("level")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return courses;
    }

    public int addCourse(String courseName, int duration, String level) {
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return -1;
            String sql = "INSERT INTO courses (course_name, duration, level) VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, courseName);
                ps.setInt(2, duration);
                ps.setString(3, level);
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public void addPrerequisite(int courseId, int prerequisiteId) {
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;
            String sql = "INSERT INTO course_prerequisites (course_id, prerequisite_id) VALUES (?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, courseId);
                ps.setInt(2, prerequisiteId);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Integer> getPrerequisites(int courseId) {
        List<Integer> prereqs = new ArrayList<>();
        String sql = "SELECT prerequisite_id FROM course_prerequisites WHERE course_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return prereqs;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, courseId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        prereqs.add(rs.getInt("prerequisite_id"));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return prereqs;
    }

    public void viewCourses() {
        List<Course> courses = getAllCourses();
        for (Course c : courses) {
            System.out.println(c);
        }
    }
}