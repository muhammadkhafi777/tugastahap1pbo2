package dao;

import config.Koneksi;
import model.Kehadiran;
import model.Pegawai;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KehadiranDAO {

    public List<Kehadiran> getAll() throws SQLException {
        List<Kehadiran> list = new ArrayList<>();
        String sql = "SELECT k.id_kehadiran, k.id_pegawai, p.nama_pegawai, p.jabatan, d.id_divisi, k.tanggal, k.status FROM kehadiran k JOIN pegawai p ON k.id_pegawai=p.id_pegawai JOIN divisi d ON p.id_divisi=d.id_divisi";
        try(Connection conn=Koneksi.getConnection();
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery(sql)){
            while(rs.next()){
                Kehadiran k = new Kehadiran();
                k.setIdKehadiran(rs.getInt("id_kehadiran"));
                Pegawai p = new Pegawai();
                p.setIdPegawai(rs.getInt("id_pegawai"));
                p.setNamaPegawai(rs.getString("nama_pegawai"));
                k.setPegawai(p);
                k.setTanggal(rs.getString("tanggal"));
                k.setStatus(rs.getString("status"));
                list.add(k);
            }
        }
        return list;
    }

    public void insert(Kehadiran k) throws SQLException {
        String sql = "INSERT INTO kehadiran(id_pegawai,tanggal,status) VALUES(?,?,?)";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,k.getPegawai().getIdPegawai());
            ps.setString(2,k.getTanggal());
            ps.setString(3,k.getStatus());
            ps.executeUpdate();
        }
    }

    public void update(Kehadiran k) throws SQLException {
        String sql = "UPDATE kehadiran SET id_pegawai=?, tanggal=?, status=? WHERE id_kehadiran=?";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,k.getPegawai().getIdPegawai());
            ps.setString(2,k.getTanggal());
            ps.setString(3,k.getStatus());
            ps.setInt(4,k.getIdKehadiran());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM kehadiran WHERE id_kehadiran=?";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }
}
