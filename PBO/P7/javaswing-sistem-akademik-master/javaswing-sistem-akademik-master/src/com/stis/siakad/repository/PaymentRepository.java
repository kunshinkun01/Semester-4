package com.stis.siakad.repository;

import com.stis.siakad.model.Payment;
import com.stis.siakad.patterns.singleton.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentRepository implements IRepository<Payment> {
    private DatabaseConnection dbConnection;

    public PaymentRepository() {
        this.dbConnection = DatabaseConnection.getInstance();
    }

    @Override
    public void save(Payment payment) {
        String sql = "INSERT INTO pembayaran (id, nim, jumlah, metode, tanggal) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, payment.getId());
            pstmt.setString(2, payment.getNim());
            pstmt.setInt(3, payment.getAmount());
            pstmt.setString(4, payment.getMethod());
            pstmt.setString(5, payment.getDate());
            pstmt.executeUpdate();
            System.out.println("[Repository] Berhasil menyimpan data pembayaran: " + payment.getId());
        } catch (SQLException e) {
            System.err.println("[Repository] Error save payment: " + e.getMessage());
        }
    }

    @Override
    public void update(Payment payment) {
        // Implementasi update jika diperlukan
    }

    @Override
    public void delete(String id) {
        String sql = "DELETE FROM pembayaran WHERE id=?";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.executeUpdate();
            System.out.println("[Repository] Berhasil menghapus data pembayaran: " + id);
        } catch (SQLException e) {
            System.err.println("[Repository] Error delete payment: " + e.getMessage());
        }
    }

    @Override
    public List<Payment> findAll() {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT * FROM pembayaran";
        try (Statement stmt = dbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                payments.add(new Payment(
                    rs.getString("id"),
                    rs.getString("nim"),
                    rs.getInt("jumlah"),
                    rs.getString("metode"),
                    rs.getString("tanggal")
                ));
            }
        } catch (SQLException e) {
            System.err.println("[Repository] Error findAll payment: " + e.getMessage());
        }
        return payments;
    }
}
