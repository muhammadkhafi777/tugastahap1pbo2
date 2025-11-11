package controller;

import dao.PegawaiDAO;
import model.Pegawai;
import view.FramePegawai;
import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class PegawaiController {
    private FramePegawai view;
    private PegawaiDAO dao;

    public PegawaiController(FramePegawai view){
        this.view = view;
        this.dao = new PegawaiDAO();
    }

    public void loadPegawai(){
        try{
            List<Pegawai> list = dao.getAll();
            view.showPegawai(list);
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error tampil pegawai: "+ex.getMessage());
        }
    }

    public void simpan(Pegawai p){
        try{
            dao.insert(p);
            loadPegawai();
            JOptionPane.showMessageDialog(view,"Pegawai tersimpan!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error simpan: "+ex.getMessage());
        }
    }

    public void ubah(Pegawai p){
        try{
            dao.update(p);
            loadPegawai();
            JOptionPane.showMessageDialog(view,"Pegawai diubah!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error ubah: "+ex.getMessage());
        }
    }

    public void hapus(int id){
        try{
            dao.delete(id);
            loadPegawai();
            JOptionPane.showMessageDialog(view,"Pegawai dihapus!");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(view,"Error hapus: "+ex.getMessage());
        }
    }
}
