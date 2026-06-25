package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;

public class UserDAO {

    public String login(
            String username,
            String password) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT role "
                  + "FROM users "
                  + "WHERE username=? "
                  + "AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                return rs.getString("role");
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public boolean registerUser(
            String username,
            String password) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO users "
                  + "(username,password,role) "
                  + "VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, "STUDENT");

            return ps.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}