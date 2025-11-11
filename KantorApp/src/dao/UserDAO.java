package dao;

import config.Koneksi;
import model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public List<User> getAll() throws SQLException {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM user";
        try(Connection conn=Koneksi.getConnection();
            Statement stmt=conn.createStatement();
            ResultSet rs=stmt.executeQuery(sql)){
            while(rs.next()){
                User u = new User();
                u.setIdUser(rs.getInt("id_user"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRole(rs.getString("role"));
                list.add(u);
            }
        }
        return list;
    }

    public void insert(User u) throws SQLException {
        String sql = "INSERT INTO user(username,password,role) VALUES(?,?,?)";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,u.getUsername());
            ps.setString(2,u.getPassword());
            ps.setString(3,u.getRole());
            ps.executeUpdate();
        }
    }

    public void update(User u) throws SQLException {
        String sql = "UPDATE user SET username=?, password=?, role=? WHERE id_user=?";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,u.getUsername());
            ps.setString(2,u.getPassword());
            ps.setString(3,u.getRole());
            ps.setInt(4,u.getIdUser());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM user WHERE id_user=?";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }

    public User login(String username,String password) throws SQLException {
        String sql = "SELECT * FROM user WHERE username=? AND password=?";
        try(Connection conn=Koneksi.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setString(1,username);
            ps.setString(2,password);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                User u = new User();
                u.setIdUser(rs.getInt("id_user"));
                u.setUsername(rs.getString("username"));
                u.setRole(rs.getString("role"));
                return u;
            }
        }
        return null;
    }
}
