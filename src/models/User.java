package models;

public class User {

    protected String userId;
    protected String username;
    protected String password;
    protected String role;

    public User() {}

    public User(String userId,
                String username,
                String password,
                String role) {

        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }
}