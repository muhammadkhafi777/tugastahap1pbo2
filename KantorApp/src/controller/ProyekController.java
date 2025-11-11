package controller;

import dao.ProyekDAO;
import model.Proyek;
import view.FrameProyek;
import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class ProyekController {
    private final FrameProyek view;
    private final ProyekDAO dao;

    public ProyekController(FrameProyek view){
        this.view = view;
        this.dao = new ProyekDAO();
    }

    public void loadProyek(){
        try{
            List<Proyek> list = dao.getAll();
            view.showProyek(list);
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error tampil proyek: "+ex.getMessage());
        }
    }

    public void simpan(Proyek p){
        try{
            dao.insert(p);
            loadProyek();
            JOptionPane.showMessageDialog(view,"Proyek tersimpan!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error simpan: "+ex.getMessage());
        }
    }

    public void ubah(Proyek p){
        try{
            dao.update(p);
            loadProyek();
            JOptionPane.showMessageDialog(view,"Proyek diubah!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error ubah: "+ex.getMessage());
        }
    }

    public void hapus(int id){
        try{
            dao.delete(id);
            loadProyek();
            JOptionPane.showMessageDialog(view,"Proyek dihapus!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error hapus: "+ex.getMessage());
        }
    }
}