package service;

import dao.UserDAO;
import dao.StudentDAO;

public class AuthenticationService {

    private UserDAO userDAO;
    private StudentDAO studentDAO;

    public AuthenticationService() {
        userDAO = new UserDAO();
        studentDAO = new StudentDAO();
    }

    public String login(String username, String password) {
        return userDAO.login(username, password);
    }

    public boolean register(String username, String password) {
        return userDAO.registerUser(username, password);
    }

    public boolean registerStudent(String username, String password, String studentId, String name, String email, String skillLevel) {
        // First register user in users table
        boolean userRegistered = userDAO.registerUser(username, password);
        if (userRegistered) {
            // Then create student profile linking back to that user
            studentDAO.addStudent(studentId, name, email, skillLevel, username);
            return true;
        }
        return false;
    }
}