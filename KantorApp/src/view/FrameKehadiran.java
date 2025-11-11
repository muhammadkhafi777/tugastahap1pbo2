package view;

import controller.KehadiranController;
import dao.PegawaiDAO;
import model.Kehadiran;
import model.Pegawai;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FrameKehadiran extends JFrame {
    private JTable tblKehadiran;
    private JComboBox<Pegawai> cbPegawai;
    private JTextField txtTanggal, txtStatus;
    private JButton btnSimpan, btnUbah, btnHapus, btnBersih;
    private KehadiranController controller;

    public FrameKehadiran(){
        setTitle("Data Kehadiran");
        setSize(700,400);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel lblPegawai = new JLabel("Pegawai:"); lblPegawai.setBounds(20,20,80,25); add(lblPegawai);
        cbPegawai = new JComboBox<>(); cbPegawai.setBounds(100,20,200,25); add(cbPegawai);
        JLabel lblTanggal = new JLabel("Tanggal:"); lblTanggal.setBounds(20,60,80,25); add(lblTanggal);
        txtTanggal = new JTextField(); txtTanggal.setBounds(100,60,200,25); add(txtTanggal);
        JLabel lblStatus = new JLabel("Status:"); lblStatus.setBounds(20,100,80,25); add(lblStatus);
        txtStatus = new JTextField(); txtStatus.setBounds(100,100,200,25); add(txtStatus);

        btnSimpan = new JButton("Simpan"); btnSimpan.setBounds(350,20,100,25); add(btnSimpan);
        btnUbah = new JButton("Ubah"); btnUbah.setBounds(350,60,100,25); add(btnUbah);
        btnHapus = new JButton("Hapus"); btnHapus.setBounds(350,100,100,25); add(btnHapus);
        btnBersih = new JButton("Bersih"); btnBersih.setBounds(350,140,100,25); add(btnBersih);

        tblKehadiran = new JTable();
        JScrollPane scroll = new JScrollPane(tblKehadiran); scroll.setBounds(20,180,640,150); add(scroll);

        controller = new KehadiranController(this);
        loadPegawai();
        controller.loadKehadiran();

        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnBersih.addActionListener(e -> bersih());

        tblKehadiran.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent evt){
                int row = tblKehadiran.getSelectedRow();
                if(row!=-1){
                    txtTanggal.setText(tblKehadiran.getValueAt(row,2).toString());
                    txtStatus.setText(tblKehadiran.getValueAt(row,3).toString());
                    int idPeg = (int) tblKehadiran.getValueAt(row,1);
                    for(int i=0;i<cbPegawai.getItemCount();i++){
                        if(cbPegawai.getItemAt(i).getIdPegawai()==idPeg){
                            cbPegawai.setSelectedIndex(i); break;
                        }
                    }
                }
            }
        });
    }

    private void loadPegawai(){
        try{
            PegawaiDAO dao = new PegawaiDAO();
            List<Pegawai> list = dao.getAll();
            cbPegawai.removeAllItems();
            for(Pegawai p : list) cbPegawai.addItem(p);
        }catch(Exception ex){ JOptionPane.showMessageDialog(this,"Error load pegawai: "+ex.getMessage()); }
    }

    public void showKehadiran(List<Kehadiran> list){
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID Kehadiran","ID Pegawai","Tanggal","Status"},0);
        for(Kehadiran k : list){
            model.addRow(new Object[]{k.getIdKehadiran(), k.getPegawai().getIdPegawai(), k.getTanggal(), k.getStatus()});
        }
        tblKehadiran.setModel(model);
    }

    private void simpan(){
        Kehadiran k = new Kehadiran();
        k.setPegawai((Pegawai)cbPegawai.getSelectedItem());
        k.setTanggal(txtTanggal.getText());
        k.setStatus(txtStatus.getText());
        controller.simpan(k);
    }

    private void ubah(){
        int row = tblKehadiran.getSelectedRow();
        if(row==-1){ JOptionPane.showMessageDialog(this,"Pilih data!"); return; }
        Kehadiran k = new Kehadiran();
        k.setIdKehadiran((int)tblKehadiran.getValueAt(row,0));
        k.setPegawai((Pegawai)cbPegawai.getSelectedItem());
        k.setTanggal(txtTanggal.getText());
        k.setStatus(txtStatus.getText());
        controller.ubah(k);
    }

    private void hapus(){
        int row = tblKehadiran.getSelectedRow();
        if(row==-1){ JOptionPane.showMessageDialog(this,"Pilih data!"); return; }
        controller.hapus((int)tblKehadiran.getValueAt(row,0));
    }

    private void bersih(){
        txtTanggal.setText(""); txtStatus.setText(""); cbPegawai.setSelectedIndex(0);
        tblKehadiran.clearSelection();
    }
}
