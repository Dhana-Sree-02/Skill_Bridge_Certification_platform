package service;

import java.io.File;
import java.io.FileWriter;

import dao.CertificationDAO;

public class CertificateGenerator {

    public void generateCertificate(String studentId, String studentName, String courseName, int courseId) {
        try {
            File folder = new File("certificates");
            if (!folder.exists()) {
                folder.mkdir();
            }

            String fileName = "certificates/certificate_" + studentId + ".txt";
            File file = new File(fileName);
            boolean appendSeparator = file.exists() && file.length() > 0;

            try (FileWriter writer = new FileWriter(file, true)) { // Open file in append mode
                if (appendSeparator) {
                    writer.write("\n\n====================================================\n");
                    writer.write("             ADDITIONAL CERTIFICATE ISSUED          \n");
                    writer.write("====================================================\n\n");
                }

                writer.write("====================================================\n");
                writer.write("             SKILLBRIDGE CERTIFICATE OF COMPLETION   \n");
                writer.write("====================================================\n\n");
                writer.write("This is to certify that\n\n");
                writer.write("                 " + studentName + "\n\n");
                writer.write("has successfully completed the course\n\n");
                writer.write("             " + courseName + "\n\n");
                writer.write("with a completion grade of 100%.\n\n");
                writer.write("Issued on: " + java.time.LocalDate.now() + "\n");
                writer.write("====================================================\n");
            }

            CertificationDAO dao = new CertificationDAO();
            dao.saveCertificate(studentId, courseId, fileName);

            System.out.println("Certificate appended successfully inside: " + fileName);
            System.out.println("Certificate database record saved successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}