package dao;

import config.Koneksi;
import model.Proyek;
import model.Divisi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProyekDAO {

    public List<Proyek> getAll() throws SQLException {
        List<Proyek> list = new ArrayList<>();
        String sql = "SELECT pr.id_proyek, pr.nama_proyek, pr.lokasi, pr.tanggal_mulai, pr.tanggal_selesai, d.id_divisi, d.nama_divisi, d.keterangan FROM proyek pr JOIN divisi d ON pr.id_divisi=d.id_divisi";
        try(Connection conn=Koneksi.getConnection();
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery(sql)){
            while(rs.next()){
                Proyek p = new Proyek();
                p.setIdProyek(rs.getInt("id_proyek"));
                p.setNamaProyek(rs.getString("nama_proyek"));
                p.setLokasi(rs.getString("lokasi"));
                p.setTanggalMulai(rs.getString("tanggal_mulai"));
                p.setTanggalSelesai(rs.getString("tanggal_selesai"));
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

    public void insert(Proyek p) throws SQLException {
        String sql = "INSERT INTO proyek(nama_proyek,lokasi,tanggal_mulai,tanggal_selesai,id_divisi) VALUES(?,?,?,?,?)";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,p.getNamaProyek());
            ps.setString(2,p.getLokasi());
            ps.setString(3,p.getTanggalMulai());
            ps.setString(4,p.getTanggalSelesai());
            ps.setInt(5,p.getDivisi().getIdDivisi());
            ps.executeUpdate();
        }
    }

    public void update(Proyek p) throws SQLException {
        String sql = "UPDATE proyek SET nama_proyek=?, lokasi=?, tanggal_mulai=?, tanggal_selesai=?, id_divisi=? WHERE id_proyek=?";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,p.getNamaProyek());
            ps.setString(2,p.getLokasi());
            ps.setString(3,p.getTanggalMulai());
            ps.setString(4,p.getTanggalSelesai());
            ps.setInt(5,p.getDivisi().getIdDivisi());
            ps.setInt(6,p.getIdProyek());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM proyek WHERE id_proyek=?";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }
}
