package com.stis.siakad.repository;

import com.stis.siakad.model.Student;
import com.stis.siakad.patterns.singleton.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaRepository implements IRepository<Student> {
    private DatabaseConnection dbConnection;

    public MahasiswaRepository() {
        this.dbConnection = DatabaseConnection.getInstance();
    }

    @Override
    public void save(Student student) {
        String sql = "INSERT INTO mahasiswa (nim, nama, jenis_kelamin, nomor_ponsel, jurusan, tahun_masuk) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, student.getNim());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getGender());
            pstmt.setString(4, student.getPhoneNumber());
            pstmt.setString(5, student.getMajor());
            pstmt.setInt(6, student.getEntryYear());
            pstmt.executeUpdate();
            System.out.println("[Repository] Berhasil menyimpan data mahasiswa: " + student.getNim());
        } catch (SQLException e) {
            System.err.println("[Repository] Error save: " + e.getMessage());
        }
    }

    @Override
    public void update(Student student) {
        String sql = "UPDATE mahasiswa SET nama=?, jenis_kelamin=?, nomor_ponsel=?, jurusan=?, tahun_masuk=? WHERE nim=?";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getGender());
            pstmt.setString(3, student.getPhoneNumber());
            pstmt.setString(4, student.getMajor());
            pstmt.setInt(5, student.getEntryYear());
            pstmt.setString(6, student.getNim());
            pstmt.executeUpdate();
            System.out.println("[Repository] Berhasil memperbarui data mahasiswa: " + student.getNim());
        } catch (SQLException e) {
            System.err.println("[Repository] Error update: " + e.getMessage());
        }
    }

    @Override
    public void delete(String nim) {
        String sql = "DELETE FROM mahasiswa WHERE nim=?";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, nim);
            pstmt.executeUpdate();
            System.out.println("[Repository] Berhasil menghapus data mahasiswa: " + nim);
        } catch (SQLException e) {
            System.err.println("[Repository] Error delete: " + e.getMessage());
        }
    }

    @Override
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa";
        try (Statement stmt = dbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                students.add(new Student(
                    rs.getString("nim"),
                    rs.getString("nama"),
                    rs.getString("jenis_kelamin"),
                    rs.getString("nomor_ponsel"),
                    rs.getString("jurusan"),
                    rs.getInt("tahun_masuk")
                ));
            }
        } catch (SQLException e) {
            System.err.println("[Repository] Error findAll: " + e.getMessage());
        }
        return students;
    }

    public int getTotalStudents() {
        String sql = "SELECT COUNT(*) FROM mahasiswa";
        try (Statement stmt = dbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println("[Repository] Error getTotalStudents: " + e.getMessage());
        }
        return 0;
    }

    public java.util.Map<String, Integer> getCountByGender() {
        java.util.Map<String, Integer> map = new java.util.HashMap<>();
        String sql = "SELECT jenis_kelamin, COUNT(*) FROM mahasiswa GROUP BY jenis_kelamin";
        try (Statement stmt = dbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                map.put(rs.getString(1), rs.getInt(2));
            }
        } catch (SQLException e) {
            System.err.println("[Repository] Error getCountByGender: " + e.getMessage());
        }
        return map;
    }

    public java.util.Map<String, Integer> getCountByMajor() {
        java.util.Map<String, Integer> map = new java.util.HashMap<>();
        String sql = "SELECT jurusan, COUNT(*) FROM mahasiswa GROUP BY jurusan";
        try (Statement stmt = dbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                map.put(rs.getString(1), rs.getInt(2));
            }
        } catch (SQLException e) {
            System.err.println("[Repository] Error getCountByMajor: " + e.getMessage());
        }
        return map;
    }
}
