package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import database.DBConnection;
import models.QuizResult;

public class QuizResultDAO {

    public void saveResult(QuizResult result) {
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;
            String sql = "INSERT INTO quiz_results (student_id, course_id, score, percentage) VALUES (?, ?, ?, ?) "
                       + "ON CONFLICT (student_id, course_id) DO UPDATE SET score = EXCLUDED.score, percentage = EXCLUDED.percentage";

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, result.getStudentId());
                ps.setInt(2, result.getCourseId());
                ps.setInt(3, result.getScore());
                ps.setDouble(4, result.getPercentage());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}