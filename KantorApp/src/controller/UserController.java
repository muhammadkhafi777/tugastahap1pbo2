package controller;

import dao.UserDAO;
import model.User;
import view.FrameUser;
import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class UserController {
    private final FrameUser view;
    private final UserDAO dao;

    public UserController(FrameUser view){
        this.view = view;
        this.dao = new UserDAO();
    }

    public void loadUser(){
        try{
            List<User> list = dao.getAll();
            view.showUser(list);
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error tampil user: "+ex.getMessage());
        }
    }

    public void simpan(User u){
        try{
            dao.insert(u);
            loadUser();
            JOptionPane.showMessageDialog(view,"User tersimpan!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error simpan: "+ex.getMessage());
        }
    }

    public void ubah(User u){
        try{
            dao.update(u);
            loadUser();
            JOptionPane.showMessageDialog(view,"User diubah!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error ubah: "+ex.getMessage());
        }
    }

    public void hapus(int id){
        try{
            dao.delete(id);
            loadUser();
            JOptionPane.showMessageDialog(view,"User dihapus!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error hapus: "+ex.getMessage());
        }
    }
}
