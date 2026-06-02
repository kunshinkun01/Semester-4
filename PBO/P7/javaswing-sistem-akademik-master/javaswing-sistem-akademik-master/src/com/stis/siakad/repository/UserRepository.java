package com.stis.siakad.repository;

import com.stis.siakad.model.User;
import com.stis.siakad.patterns.singleton.DatabaseConnection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository {
    private DatabaseConnection dbConnection;

    public UserRepository() {
        this.dbConnection = DatabaseConnection.getInstance();
    }

    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("[UserRepository] Login Error: " + e.getMessage());
        }
        return null;
    }

    public void initializeDefaultUser() {
        String checkSql = "SELECT COUNT(*) FROM users";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(checkSql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next() && rs.getInt(1) == 0) {
                String insertSql = "INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'BAAK')";
                dbConnection.query(insertSql);
                System.out.println("[UserRepository] Default user created: admin/admin123");
            }
        } catch (SQLException e) {
            // Tabel mungkin belum ada, kita coba buat jika gagal
            try {
                dbConnection.query("CREATE TABLE IF NOT EXISTS users (username VARCHAR(50) PRIMARY KEY, password VARCHAR(50), role VARCHAR(50))");
                dbConnection.query("INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'BAAK')");
                System.out.println("[UserRepository] Table users created and default user added.");
            } catch (Exception ex) {
                System.err.println("[UserRepository] Initialization Error: " + ex.getMessage());
            }
        }
    }
}
