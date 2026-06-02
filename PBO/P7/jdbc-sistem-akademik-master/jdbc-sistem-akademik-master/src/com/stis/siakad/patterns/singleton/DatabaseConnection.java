package com.stis.siakad.patterns.singleton;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    private static DatabaseConnection instance;
    private final Connection connection;
    private final String url = "jdbc:mysql://localhost:3306/siakad";
    private final String username = "root";
    private final String password = "adminx"; // Sesuaikan dengan password mysql anda

    private DatabaseConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(url, username, password);
            System.out.println("[Singleton] Koneksi JDBC ke MySQL berhasil dimulai.");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(
                "[Singleton] MySQL JDBC Driver tidak ditemukan. Pastikan dependency mysql-connector-j tersedia.",
                e
            );
        } catch (SQLException e) {
            throw new IllegalStateException(
                "[Singleton] Gagal membuat koneksi ke database. Periksa URL, username, password, dan status MySQL.",
                e
            );
        }
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    public void query(String sql) {
        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("[Database] Menjalankan query: " + sql);
        } catch (SQLException e) {
            throw new IllegalStateException("[Database] Query Error: " + e.getMessage(), e);
        }
    }
}
