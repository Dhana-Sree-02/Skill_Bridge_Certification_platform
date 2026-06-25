package service;

import dao.EnrollmentDAO;
import models.Enrollment;

public class EnrollmentRecord {

    private EnrollmentDAO dao;

    public EnrollmentRecord() {

        dao = new EnrollmentDAO();
    }

    public void enrollStudent(
            Enrollment enrollment) {

        dao.enrollStudent(
                enrollment);
    }
}