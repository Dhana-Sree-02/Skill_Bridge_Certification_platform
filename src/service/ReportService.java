package service;

import database.DBConnection;
import dao.ReportDAO;

import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReportService {

    private ReportDAO reportDAO;

    public ReportService() {
        reportDAO = new ReportDAO();
    }

    public void generateStudentReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================================\n");
        sb.append("                  STUDENT RECORDS REPORT                 \n");
        sb.append("=========================================================\n");
        sb.append(String.format("%-12s | %-20s | %-30s | %-12s\n", "Student ID", "Name", "Email", "Skill Level"));
        sb.append("---------------------------------------------------------\n");

        String sql = "SELECT * FROM students";
        try (Connection con = DBConnection.getConnection()) {
            if (con != null) {
                try (PreparedStatement ps = con.prepareStatement(sql);
                     ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        sb.append(String.format("%-12s | %-20s | %-30s | %-12s\n",
                                rs.getString("student_id"),
                                rs.getString("name"),
                                rs.getString("email"),
                                rs.getString("skill_level")
                        ));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        sb.append("=========================================================\n");
        writeReport("student_report", sb.toString());
        reportDAO.saveReport("student_report.txt", "STUDENT");
    }

    public void generateCourseReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================================\n");
        sb.append("                   COURSE CATALOG REPORT                 \n");
        sb.append("=========================================================\n");
        sb.append(String.format("%-10s | %-30s | %-10s | %-12s\n", "Course ID", "Course Name", "Duration", "Level"));
        sb.append("---------------------------------------------------------\n");

        String sql = "SELECT * FROM courses";
        try (Connection con = DBConnection.getConnection()) {
            if (con != null) {
                try (PreparedStatement ps = con.prepareStatement(sql);
                     ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        sb.append(String.format("%-10d | %-30s | %-10d | %-12s\n",
                                rs.getInt("course_id"),
                                rs.getString("course_name"),
                                rs.getInt("duration"),
                                rs.getString("level")
                        ));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        sb.append("=========================================================\n");
        writeReport("course_report", sb.toString());
        reportDAO.saveReport("course_report.txt", "COURSE");
    }

    public void generateProgressReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================================\n");
        sb.append("                  STUDENT PROGRESS REPORT                \n");
        sb.append("=========================================================\n");
        sb.append(String.format("%-12s | %-25s | %-10s | %-10s\n", "Student ID", "Course Name", "Progress", "Status"));
        sb.append("---------------------------------------------------------\n");

        String sql = "SELECT p.student_id, c.course_name, p.progress_percentage, "
                   + "COALESCE((SELECT status FROM enrollments WHERE student_id = p.student_id AND course_id = p.course_id), 'ENROLLED') as status "
                   + "FROM progress p JOIN courses c ON p.course_id = c.course_id";

        try (Connection con = DBConnection.getConnection()) {
            if (con != null) {
                try (PreparedStatement ps = con.prepareStatement(sql);
                     ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        sb.append(String.format("%-12s | %-25s | %-9.1f%% | %-10s\n",
                                rs.getString("student_id"),
                                rs.getString("course_name"),
                                rs.getDouble("progress_percentage"),
                                rs.getString("status")
                        ));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        sb.append("=========================================================\n");
        writeReport("progress_report", sb.toString());
        reportDAO.saveReport("progress_report.txt", "PROGRESS");
    }

    public void generateAnalyticsReport() {
        int studentCount = 0;
        int courseCount = 0;
        int certificateCount = 0;
        double progressSum = 0.0;
        int progressCount = 0;
        java.util.List<String> courseEnrollmentList = new java.util.ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {
            if (con != null) {
                // Total Students
                try (PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM students");
                     ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) studentCount = rs.getInt(1);
                }
                // Total Courses
                try (PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM courses");
                     ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) courseCount = rs.getInt(1);
                }
                // Total Certificates
                try (PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM certificates");
                     ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) certificateCount = rs.getInt(1);
                }
                // Average Progress
                try (PreparedStatement ps = con.prepareStatement("SELECT progress_percentage FROM progress");
                     ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        progressSum += rs.getDouble(1);
                        progressCount++;
                    }
                }
                // Course enrollment counts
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
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        double avgProgress = progressCount > 0 ? (progressSum / progressCount) : 0.0;

        StringBuilder sb = new StringBuilder();
        sb.append("=========================================================\n");
        sb.append("                  PLATFORM ANALYTICS REPORT              \n");
        sb.append("=========================================================\n");
        sb.append("Generated On: ").append(java.time.LocalDate.now()).append("\n\n");
        sb.append(String.format("Total Students Registered  : %d\n", studentCount));
        sb.append(String.format("Total Courses Offered      : %d\n", courseCount));
        sb.append(String.format("Total Certificates Issued  : %d\n", certificateCount));
        sb.append(String.format("Average Student Progress   : %.2f%%\n\n", avgProgress));
        sb.append("Members Joined per Course:\n");
        for (String entry : courseEnrollmentList) {
            sb.append("- ").append(entry).append("\n");
        }
        sb.append("=========================================================\n");

        writeReport("analytics_report", sb.toString());
        reportDAO.saveReport("analytics_report.txt", "ANALYTICS");
    }

    private void writeReport(String fileName, String content) {
        try {
            File folder = new File("reports");
            if (!folder.exists()) {
                folder.mkdir();
            }

            try (FileWriter writer = new FileWriter("reports/" + fileName + ".txt")) {
                writer.write(content);
            }
            System.out.println("Report file generated successfully: reports/" + fileName + ".txt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}