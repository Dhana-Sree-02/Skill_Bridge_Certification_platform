package models;

import java.time.LocalDate;

public class Report {

    private int reportId;
    private String reportName;
    private String reportType;
    private LocalDate generatedDate;

    public Report(int reportId,
                  String reportName,
                  String reportType,
                  LocalDate generatedDate) {

        this.reportId = reportId;
        this.reportName = reportName;
        this.reportType = reportType;
        this.generatedDate = generatedDate;
    }

    public int getReportId() {
        return reportId;
    }

    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public LocalDate getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(LocalDate generatedDate) {
        this.generatedDate = generatedDate;
    }

    @Override
    public String toString() {
        return "Report ID: " + reportId +
               "\nReport Name: " + reportName +
               "\nReport Type: " + reportType +
               "\nGenerated Date: " + generatedDate;
    }
}