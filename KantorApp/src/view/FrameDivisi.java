package view;

import dao.DivisiDAO;
import model.Divisi;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;

public class FrameDivisi extends JFrame {

    private JTable tabelDivisi;
    private JTextField txtId, txtNama, txtKeterangan;
    private JButton btnSimpan, btnUbah, btnHapus, btnBersihkan;
    private DivisiDAO dao;

    public FrameDivisi() {
        setTitle("Data Divisi");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        dao = new DivisiDAO();

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(20, 20, 100, 25); add(lblId);
        txtId = new JTextField(); txtId.setBounds(120, 20, 150, 25); txtId.setEditable(false); add(txtId);

        JLabel lblNama = new JLabel("Nama Divisi");
        lblNama.setBounds(20, 50, 100, 25); add(lblNama);
        txtNama = new JTextField(); txtNama.setBounds(120, 50, 150, 25); add(txtNama);

        JLabel lblKet = new JLabel("Keterangan");
        lblKet.setBounds(20, 80, 100, 25); add(lblKet);
        txtKeterangan = new JTextField(); txtKeterangan.setBounds(120, 80, 150, 25); add(txtKeterangan);

        btnSimpan = new JButton("Simpan"); btnSimpan.setBounds(300, 20, 100, 25); add(btnSimpan);
        btnUbah = new JButton("Ubah"); btnUbah.setBounds(300, 50, 100, 25); add(btnUbah);
        btnHapus = new JButton("Hapus"); btnHapus.setBounds(300, 80, 100, 25); add(btnHapus);
        btnBersihkan = new JButton("Bersihkan"); btnBersihkan.setBounds(300, 110, 100, 25); add(btnBersihkan);

        tabelDivisi = new JTable();
        JScrollPane scroll = new JScrollPane(tabelDivisi); scroll.setBounds(20, 150, 550, 200); add(scroll);

        tampilData();

        // Event tombol
        btnSimpan.addActionListener(e -> simpanDivisi());
        btnUbah.addActionListener(e -> ubahDivisi());
        btnHapus.addActionListener(e -> hapusDivisi());
        btnBersihkan.addActionListener(e -> bersihkanForm());

        tabelDivisi.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tabelDivisi.getSelectedRow();
                if(row >=0){
                    txtId.setText(tabelDivisi.getValueAt(row,0).toString());
                    txtNama.setText(tabelDivisi.getValueAt(row,1).toString());
                    txtKeterangan.setText(tabelDivisi.getValueAt(row,2).toString());
                }
            }
        });
    }

    private void tampilData(){
        try{
            List<Divisi> list = dao.getAll();
            String[] header = {"ID","Nama Divisi","Keterangan"};
            DefaultTableModel model = new DefaultTableModel(header,0);
            for(Divisi d:list){
                Object[] row = {d.getIdDivisi(), d.getNamaDivisi(), d.getKeterangan()};
                model.addRow(row);
            }
            tabelDivisi.setModel(model);
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(this,"Error tampil data: "+ex.getMessage());
        }
    }

    private void simpanDivisi(){
        try{
            Divisi d = new Divisi();
            d.setNamaDivisi(txtNama.getText());
            d.setKeterangan(txtKeterangan.getText());
            dao.insert(d);
            JOptionPane.showMessageDialog(this,"Divisi berhasil disimpan!");
            tampilData();
            bersihkanForm();
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(this,"Error simpan: "+ex.getMessage());
        }
    }

    private void ubahDivisi(){
        try{
            if(txtId.getText().isEmpty()) return;
            Divisi d = new Divisi();
            d.setIdDivisi(Integer.parseInt(txtId.getText()));
            d.setNamaDivisi(txtNama.getText());
            d.setKeterangan(txtKeterangan.getText());
            dao.update(d);
            JOptionPane.showMessageDialog(this,"Divisi berhasil diubah!");
            tampilData();
            bersihkanForm();
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(this,"Error ubah: "+ex.getMessage());
        }
    }

    private void hapusDivisi(){
        try{
            if(txtId.getText().isEmpty()) return;
            int konfirmasi = JOptionPane.showConfirmDialog(this,"Hapus divisi ini?","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if(konfirmasi == JOptionPane.YES_OPTION){
                dao.delete(Integer.parseInt(txtId.getText()));
                JOptionPane.showMessageDialog(this,"Divisi berhasil dihapus!");
                tampilData();
                bersihkanForm();
            }
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(this,"Error hapus: "+ex.getMessage());
        }
    }

    private void bersihkanForm(){
        txtId.setText("");
        txtNama.setText("");
        txtKeterangan.setText("");
        tabelDivisi.clearSelection();
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new FrameDivisi().setVisible(true));
    }
}
