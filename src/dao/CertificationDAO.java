package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import models.Certification;

public class CertificationDAO {

    public void saveCertificate(String studentId, int courseId, String certificatePath) {
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;
            String sql = "INSERT INTO certificates (student_id, course_id, certificate_path, issue_date) VALUES (?, ?, ?, CURRENT_DATE) "
                       + "ON CONFLICT (student_id, course_id) DO UPDATE SET certificate_path = EXCLUDED.certificate_path, issue_date = CURRENT_DATE";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, studentId);
                ps.setInt(2, courseId);
                ps.setString(3, certificatePath);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Certification> getCertificates() {
        List<Certification> certificates = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return certificates;
            String sql = "SELECT * FROM certificates";
            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Certification cert = new Certification(
                            rs.getInt("certificate_id"),
                            rs.getString("student_id"),
                            rs.getInt("course_id"),
                            rs.getDate("issue_date").toLocalDate()
                    );
                    certificates.add(cert);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return certificates;
    }
}