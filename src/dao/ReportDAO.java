package dao;

import database.DBConnection;
import models.Report;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportDAO {

    public void saveReport(String name, String type) {
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return;
            String sql = "INSERT INTO reports (report_name, report_type, generated_date) VALUES (?, ?, CURRENT_DATE)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setString(2, type);
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Report> getReports() {
        List<Report> reports = new ArrayList<>();
        String sql = "SELECT * FROM reports";
        try (Connection con = DBConnection.getConnection()) {
            if (con == null) return reports;
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                while (rs.next()) {
                    reports.add(new Report(
                            rs.getInt("report_id"),
                            rs.getString("report_name"),
                            rs.getString("report_type"),
                            rs.getDate("generated_date").toLocalDate()
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return reports;
    }
}