package controller;

import config.Koneksi;
import java.sql.*;
import java.util.*;
import model.Divisi;

public class DivisiController {

    public void insert(Divisi d) {
        String sql = "INSERT INTO tbl_divisi(nama_divisi, keterangan) VALUES(?,?)";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, d.getNamaDivisi());
            pst.setString(2, d.getKeterangan());
            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error insert Divisi: " + e.getMessage());
        }
    }

    public void update(Divisi d) {
        String sql = "UPDATE tbl_divisi SET keterangan=? WHERE nama_divisi=?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, d.getKeterangan());
            pst.setString(2, d.getNamaDivisi());
            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error update Divisi: " + e.getMessage());
        }
    }

    public void delete(String nama) {
        String sql = "DELETE FROM tbl_divisi WHERE nama_divisi=?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, nama);
            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error delete Divisi: " + e.getMessage());
        }
    }

    public List<Divisi> getAll() {
        List<Divisi> list = new ArrayList<>();
        String sql = "SELECT * FROM tbl_divisi";
        try (Connection conn = Koneksi.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Divisi d = new Divisi();
                d.setNamaDivisi(rs.getString("nama_divisi"));
                d.setKeterangan(rs.getString("keterangan"));
                list.add(d);
            }
        } catch (SQLException e) {
            System.out.println("Error getAll Divisi: " + e.getMessage());
        }
        return list;
    }
}
