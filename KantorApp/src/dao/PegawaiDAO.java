package dao;

import config.Koneksi;
import model.Pegawai;
import model.Divisi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PegawaiDAO {

    public List<Pegawai> getAll() throws SQLException {
        List<Pegawai> list = new ArrayList<>();
        String sql = "SELECT p.id_pegawai, p.nama_pegawai, p.jabatan, d.id_divisi, d.nama_divisi, d.keterangan FROM pegawai p JOIN divisi d ON p.id_divisi=d.id_divisi";
        try(Connection conn=Koneksi.getConnection();
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery(sql)){
            while(rs.next()){
                Pegawai p = new Pegawai();
                p.setIdPegawai(rs.getInt("id_pegawai"));
                p.setNamaPegawai(rs.getString("nama_pegawai"));
                p.setJabatan(rs.getString("jabatan"));
                Divisi d = new Divisi();
                d.setIdDivisi(rs.getInt("id_divisi"));
                d.setNamaDivisi(rs.getString("nama_divisi"));
                d.setKeterangan(rs.getString("keterangan"));
                p.setDivisi(d);
                list.add(p);
            }
        }
        return list;
    }

    public void insert(Pegawai p) throws SQLException {
        String sql = "INSERT INTO pegawai(nama_pegawai,jabatan,id_divisi) VALUES(?,?,?)";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,p.getNamaPegawai());
            ps.setString(2,p.getJabatan());
            ps.setInt(3,p.getDivisi().getIdDivisi());
            ps.executeUpdate();
        }
    }

    public void update(Pegawai p) throws SQLException {
        String sql = "UPDATE pegawai SET nama_pegawai=?, jabatan=?, id_divisi=? WHERE id_pegawai=?";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,p.getNamaPegawai());
            ps.setString(2,p.getJabatan());
            ps.setInt(3,p.getDivisi().getIdDivisi());
            ps.setInt(4,p.getIdPegawai());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM pegawai WHERE id_pegawai=?";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }
}
