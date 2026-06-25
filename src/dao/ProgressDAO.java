package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProgressDAO {

    public void updateProgress(String studentId, int courseId, double percentage) {
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;
            // Using PostgreSQL ON CONFLICT for upsert
            String sql = "INSERT INTO progress (student_id, course_id, progress_percentage) VALUES (?, ?, ?) "
                       + "ON CONFLICT (student_id, course_id) DO UPDATE SET progress_percentage = EXCLUDED.progress_percentage";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, studentId);
                ps.setInt(2, courseId);
                ps.setDouble(3, percentage);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public double getProgress(String studentId, int courseId) {
        String sql = "SELECT progress_percentage FROM progress WHERE student_id = ? AND course_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return 0.0;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, studentId);
                ps.setInt(2, courseId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return rs.getDouble("progress_percentage");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0.0;
    }
}