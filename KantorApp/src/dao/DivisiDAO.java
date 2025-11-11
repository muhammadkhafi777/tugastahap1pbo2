package dao;

import config.Koneksi;
import model.Divisi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DivisiDAO {

    public List<Divisi> getAll() throws SQLException {
        List<Divisi> list = new ArrayList<>();
        String sql = "SELECT * FROM divisi";
        try(Connection conn = Koneksi.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)){
            while(rs.next()){
                Divisi d = new Divisi();
                d.setIdDivisi(rs.getInt("id_divisi"));
                d.setNamaDivisi(rs.getString("nama_divisi"));
                d.setKeterangan(rs.getString("keterangan"));
                list.add(d);
            }
        }
        return list;
    }

    public void insert(Divisi d) throws SQLException {
        String sql = "INSERT INTO divisi(nama_divisi,keterangan) VALUES(?,?)";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,d.getNamaDivisi());
            ps.setString(2,d.getKeterangan());
            ps.executeUpdate();
        }
    }

    public void update(Divisi d) throws SQLException {
        String sql = "UPDATE divisi SET nama_divisi=?, keterangan=? WHERE id_divisi=?";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,d.getNamaDivisi());
            ps.setString(2,d.getKeterangan());
            ps.setInt(3,d.getIdDivisi());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM divisi WHERE id_divisi=?";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }
}
