package dao;

import database.DBConnection;
import models.Recommendation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecommendationDAO {

    public void saveRecommendation(String studentId, int courseId, String type) {
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;
            String sql = "INSERT INTO recommendations (student_id, recommended_course_id, recommendation_type) VALUES (?, ?, ?) "
                       + "ON CONFLICT (student_id, recommended_course_id) DO UPDATE SET recommendation_type = EXCLUDED.recommendation_type";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, studentId);
                ps.setInt(2, courseId);
                ps.setString(3, type);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Recommendation> getRecommendations() {
        List<Recommendation> list = new ArrayList<>();
        String sql = "SELECT * FROM recommendations";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return list;
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    list.add(new Recommendation(
                            rs.getString("student_id"),
                            rs.getInt("recommended_course_id"),
                            rs.getString("recommendation_type")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Recommendation> getRecommendationsForStudent(String studentId) {
        List<Recommendation> list = new ArrayList<>();
        String sql = "SELECT * FROM recommendations WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return list;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, studentId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        list.add(new Recommendation(
                                rs.getString("student_id"),
                                rs.getInt("recommended_course_id"),
                                rs.getString("recommendation_type")
                        ));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}