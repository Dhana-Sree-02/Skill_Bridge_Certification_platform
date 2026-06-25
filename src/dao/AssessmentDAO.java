package dao;

import database.DBConnection;
import models.Assessment;
import models.Question;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AssessmentDAO {

    public Assessment getAssessmentForCourse(int courseId) {
        String sql = "SELECT * FROM assessments WHERE course_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return null;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, courseId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Assessment(
                                rs.getInt("assessment_id"),
                                rs.getInt("course_id"),
                                rs.getString("title"),
                                rs.getInt("max_marks")
                        );
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Question> getQuestionsForCourse(int courseId) {
        List<Question> questions = new ArrayList<>();
        Assessment assessment = getAssessmentForCourse(courseId);
        if (assessment == null) return questions;

        String sql = "SELECT * FROM questions WHERE assessment_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return questions;
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, assessment.getAssessmentId());
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        questions.add(new Question(
                                rs.getInt("question_id"),
                                rs.getString("question_text"),
                                rs.getString("option1"),
                                rs.getString("option2"),
                                rs.getString("option3"),
                                rs.getString("option4"),
                                rs.getInt("correct_answer")
                        ));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return questions;
    }

    public void viewAssessments() {
        String sql = "SELECT a.title, c.course_name FROM assessments a JOIN courses c ON a.course_id = c.course_id";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    System.out.println("Quiz: " + rs.getString("title") + " for Course: " + rs.getString("course_name"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int addAssessment(int courseId, String title, int maxMarks) {
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return -1;
            String sql = "INSERT INTO assessments (course_id, title, max_marks) VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, courseId);
                ps.setString(2, title);
                ps.setInt(3, maxMarks);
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

    public void addQuestion(int assessmentId, String questionText, String option1, String option2, String option3, String option4, int correctOption) {
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;
            String sql = "INSERT INTO questions (assessment_id, question_text, option1, option2, option3, option4, correct_answer) VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, assessmentId);
                ps.setString(2, questionText);
                ps.setString(3, option1);
                ps.setString(4, option2);
                ps.setString(5, option3);
                ps.setString(6, option4);
                ps.setInt(7, correctOption);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}