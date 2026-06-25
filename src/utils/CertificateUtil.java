package utils;

public class CertificateUtil {

    public static String createCertificateText(
            String studentName,
            String courseName) {

        return
            "================================\n"
          + "SKILLBRIDGE CERTIFICATE\n\n"
          + "Student : "
          + studentName
          + "\nCourse : "
          + courseName
          + "\nCompletion : 100%\n"
          + "================================";
    }
}