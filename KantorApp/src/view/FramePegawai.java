package view;

import controller.PegawaiController;
import model.Pegawai;
import model.Divisi;
import dao.DivisiDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FramePegawai extends JFrame {
    private JTable tblPegawai;
    private JTextField txtNama, txtJabatan;
    private JComboBox<Divisi> cbDivisi;
    private JButton btnSimpan, btnUbah, btnHapus, btnBersih;

    private PegawaiController controller;

    public FramePegawai(){
        setTitle("Data Pegawai");
        setSize(700,400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblNama = new JLabel("Nama:");
        lblNama.setBounds(20,20,80,25); add(lblNama);
        txtNama = new JTextField(); txtNama.setBounds(100,20,200,25); add(txtNama);

        JLabel lblJabatan = new JLabel("Jabatan:");
        lblJabatan.setBounds(20,60,80,25); add(lblJabatan);
        txtJabatan = new JTextField(); txtJabatan.setBounds(100,60,200,25); add(txtJabatan);

        JLabel lblDivisi = new JLabel("Divisi:");
        lblDivisi.setBounds(20,100,80,25); add(lblDivisi);
        cbDivisi = new JComboBox<>();
        cbDivisi.setBounds(100,100,200,25); add(cbDivisi);

        btnSimpan = new JButton("Simpan"); btnSimpan.setBounds(350,20,100,25); add(btnSimpan);
        btnUbah = new JButton("Ubah"); btnUbah.setBounds(350,60,100,25); add(btnUbah);
        btnHapus = new JButton("Hapus"); btnHapus.setBounds(350,100,100,25); add(btnHapus);
        btnBersih = new JButton("Bersih"); btnBersih.setBounds(350,140,100,25); add(btnBersih);

        tblPegawai = new JTable();
        JScrollPane scroll = new JScrollPane(tblPegawai);
        scroll.setBounds(20,180,640,150); add(scroll);

        controller = new PegawaiController(this);
        loadDivisi();
        controller.loadPegawai();

        // Button Actions
        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnBersih.addActionListener(e -> bersih());

        tblPegawai.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt){
                int row = tblPegawai.getSelectedRow();
                if(row != -1){
                    txtNama.setText(tblPegawai.getValueAt(row,1).toString());
                    txtJabatan.setText(tblPegawai.getValueAt(row,2).toString());
                    int idDivisi = (int) tblPegawai.getValueAt(row,3);
                    for(int i=0;i<cbDivisi.getItemCount();i++){
                        if(cbDivisi.getItemAt(i).getIdDivisi()==idDivisi){
                            cbDivisi.setSelectedIndex(i); break;
                        }
                    }
                }
            }
        });
    }

    private void loadDivisi(){
        try{
            DivisiDAO dao = new DivisiDAO();
            List<Divisi> list = dao.getAll();
            cbDivisi.removeAllItems();
            for(Divisi d : list) cbDivisi.addItem(d);
        }catch(Exception ex){ JOptionPane.showMessageDialog(this,"Error load divisi: "+ex.getMessage()); }
    }

    public void showPegawai(List<Pegawai> list){
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID","Nama","Jabatan","ID Divisi"},0);
        for(Pegawai p : list){
            model.addRow(new Object[]{p.getIdPegawai(), p.getNamaPegawai(), p.getJabatan(), p.getDivisi().getIdDivisi()});
        }
        tblPegawai.setModel(model);
    }

    private void simpan(){
        Pegawai p = new Pegawai();
        p.setNamaPegawai(txtNama.getText());
        p.setJabatan(txtJabatan.getText());
        p.setDivisi((Divisi)cbDivisi.getSelectedItem());
        controller.simpan(p);
    }

    private void ubah(){
        int row = tblPegawai.getSelectedRow();
        if(row==-1){ JOptionPane.showMessageDialog(this,"Pilih data pegawai!"); return; }
        Pegawai p = new Pegawai();
        p.setIdPegawai((int) tblPegawai.getValueAt(row,0));
        p.setNamaPegawai(txtNama.getText());
        p.setJabatan(txtJabatan.getText());
        p.setDivisi((Divisi)cbDivisi.getSelectedItem());
        controller.ubah(p);
    }

    private void hapus(){
        int row = tblPegawai.getSelectedRow();
        if(row==-1){ JOptionPane.showMessageDialog(this,"Pilih data pegawai!"); return; }
        int id = (int) tblPegawai.getValueAt(row,0);
        controller.hapus(id);
    }

    private void bersih(){
        txtNama.setText(""); txtJabatan.setText(""); cbDivisi.setSelectedIndex(0);
        tblPegawai.clearSelection();
    }
}
