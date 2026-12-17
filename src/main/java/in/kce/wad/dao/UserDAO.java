package in.kce.wad.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import in.kce.wad.model.User;
import in.kce.wad.util.DBUtil;

public class UserDAO {

    // MySQL error code for "Duplicate entry" (unique key violated)
    private static final int DUPLICATE_KEY = 1062;

    // Returns true if inserted, false if the username already exists
    public boolean register(User u) throws SQLException {
        String sql = "INSERT INTO candidate_users (username, password, email) VALUES (?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getEmail());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            if (e.getErrorCode() == DUPLICATE_KEY) {
                return false;
            }
            throw e;
        }
    }

    // Returns true if the username and password match a row
    public boolean login(String username, String password) throws SQLException {
        String sql = "SELECT id FROM candidate_users WHERE username = ? AND password = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public List<User> getAllUsers() throws SQLException {
        String sql = "SELECT id, username, email FROM candidate_users ORDER BY id";
        List<User> users = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));   // password is not loaded
                users.add(u);
            }
        }
        return users;
    }
    // Modification 1: find one user by username (used for the email on the Welcome page)
    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT id, username, email FROM candidate_users WHERE username = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    // Modification 2: list users whose email ends with the given domain, e.g. "kce.ac.in"
    public List<User> searchByEmailDomain(String domain) throws SQLException {
        String sql = "SELECT id, username, email FROM candidate_users WHERE email LIKE ? ORDER BY id";
        List<User> users = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%@" + domain);   // the value goes through PreparedStatement, not string concatenation in SQL
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    users.add(mapRow(rs));
                }
            }
        }
        return users;
    }

    // Modification 4: delete one user by id
    public boolean deleteUser(int id) throws SQLException {
        String sql = "DELETE FROM candidate_users WHERE id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // Helper: builds a User from the current row (no password)
    private User mapRow(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        return u;
    }
}