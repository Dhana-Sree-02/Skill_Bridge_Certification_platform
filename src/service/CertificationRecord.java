package service;

import dao.CertificationDAO;
import models.Certification;

import java.util.List;

public class CertificationRecord {

    private CertificationDAO dao;

    public CertificationRecord() {

        dao = new CertificationDAO();
    }

    public void loadCertificates() {

        List<Certification> certs =
                dao.getCertificates();

        for(Certification c : certs) {

            System.out.println(
                    "Certificate ID : "
                    + c.getCertificateId());

            System.out.println(
                    "Student ID : "
                    + c.getStudentId());

            System.out.println(
                    "Course ID : "
                    + c.getCourseId());

            System.out.println(
                    "Issue Date : "
                    + c.getIssueDate());

            System.out.println("----------------");
        }
    }
}