package controller;

import dao.KehadiranDAO;
import model.Kehadiran;
import view.FrameKehadiran;
import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class KehadiranController {
    private FrameKehadiran view;
    private KehadiranDAO dao;

    public KehadiranController(FrameKehadiran view){
        this.view = view;
        this.dao = new KehadiranDAO();
    }

    public void loadKehadiran(){
        try{
            List<Kehadiran> list = dao.getAll();
            view.showKehadiran(list);
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error tampil kehadiran: "+ex.getMessage());
        }
    }

    public void simpan(Kehadiran k){
        try{
            dao.insert(k);
            loadKehadiran();
            JOptionPane.showMessageDialog(view,"Kehadiran tersimpan!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error simpan: "+ex.getMessage());
        }
    }

    public void ubah(Kehadiran k){
        try{
            dao.update(k);
            loadKehadiran();
            JOptionPane.showMessageDialog(view,"Kehadiran diubah!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error ubah: "+ex.getMessage());
        }
    }

    public void hapus(int id){
        try{
            dao.delete(id);
            loadKehadiran();
            JOptionPane.showMessageDialog(view,"Kehadiran dihapus!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error hapus: "+ex.getMessage());
        }
    }
}
