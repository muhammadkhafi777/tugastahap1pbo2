package controller;

import config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginController {

    // Login Method yang mengembalikan array [status, role]
    public static String[] login(String username, String password) {
        String[] result = {"false", "User"}; // default: gagal, role User
        String sql = "SELECT * FROM user WHERE username=? AND password=?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    result[0] = "true"; // login berhasil
                    result[1] = rs.getString("role"); // ambil role dari database
                }
            }

        } catch (SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(null, "Terjadi kesalahan koneksi: " + ex.getMessage());
        }

        return result;
    }
}