package view;

import controller.ProyekController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import model.Proyek;
import model.Divisi;

public class FrameProyek extends JFrame {
    private JTextField txtIdProyek, txtNamaProyek, txtLokasi, txtTanggalMulai, txtTanggalSelesai, txtIdDivisi;
    private JButton btnSimpan, btnUbah, btnHapus, btnBersih;
    private JTable table;
    private DefaultTableModel model;
    private final ProyekController controller;

    public FrameProyek() {
        controller = new ProyekController(this);
        initializeUI();
        setupEventListeners();
        loadData();
    }

    private void initializeUI() {
        setTitle("Data Proyek");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Form Panel
        JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        form.add(new JLabel("ID Proyek:"));
        txtIdProyek = new JTextField();
        txtIdProyek.setEditable(false);
        form.add(txtIdProyek);

        form.add(new JLabel("Nama Proyek:"));
        txtNamaProyek = new JTextField();
        form.add(txtNamaProyek);

        form.add(new JLabel("Lokasi:"));
        txtLokasi = new JTextField();
        form.add(txtLokasi);

        form.add(new JLabel("Tanggal Mulai (YYYY-MM-DD):"));
        txtTanggalMulai = new JTextField();
        form.add(txtTanggalMulai);

        form.add(new JLabel("Tanggal Selesai (YYYY-MM-DD):"));
        txtTanggalSelesai = new JTextField();
        form.add(txtTanggalSelesai);

        form.add(new JLabel("ID Divisi:"));
        txtIdDivisi = new JTextField();
        form.add(txtIdDivisi);

        add(form, BorderLayout.NORTH);

        // Button Panel
        JPanel tombol = new JPanel();
        btnSimpan = new JButton("Simpan");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");
        btnBersih = new JButton("Bersihkan");
        tombol.add(btnSimpan);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnBersih);
        add(tombol, BorderLayout.SOUTH);

        // Table
        model = new DefaultTableModel(new String[]{
            "ID Proyek", "Nama Proyek", "Lokasi", "Tanggal Mulai", "Tanggal Selesai", "ID Divisi"
        }, 0);
        table = new JTable(model);
        
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                selectRowData(table.getSelectedRow());
            }
        });
        
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void setupEventListeners() {
        btnSimpan.addActionListener(e -> simpanData());
        btnUbah.addActionListener(e -> ubahData());
        btnHapus.addActionListener(e -> hapusData());
        btnBersih.addActionListener(e -> bersihForm());
    }

    private void loadData() {
        controller.loadProyek();
    }

    private void simpanData() {
        try {
            if (txtNamaProyek.getText().trim().isEmpty() || 
                txtLokasi.getText().trim().isEmpty() || 
                txtTanggalMulai.getText().trim().isEmpty() || 
                txtTanggalSelesai.getText().trim().isEmpty() ||
                txtIdDivisi.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field harus diisi!");
                return;
            }

            Proyek proyek = new Proyek();
            proyek.setNamaProyek(txtNamaProyek.getText().trim());
            proyek.setLokasi(txtLokasi.getText().trim());
            proyek.setTanggalMulai(txtTanggalMulai.getText().trim());
            proyek.setTanggalSelesai(txtTanggalSelesai.getText().trim());
            
            Divisi divisi = new Divisi();
            divisi.setIdDivisi(Integer.parseInt(txtIdDivisi.getText().trim()));
            proyek.setDivisi(divisi);

            controller.simpan(proyek);
            bersihForm();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID Divisi harus angka!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void ubahData() {
        try {
            if (txtIdProyek.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pilih data yang akan diubah dari tabel!");
                return;
            }

            if (txtNamaProyek.getText().trim().isEmpty() || 
                txtLokasi.getText().trim().isEmpty() || 
                txtTanggalMulai.getText().trim().isEmpty() || 
                txtTanggalSelesai.getText().trim().isEmpty() ||
                txtIdDivisi.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field harus diisi!");
                return;
            }

            Proyek proyek = new Proyek();
            proyek.setIdProyek(Integer.parseInt(txtIdProyek.getText().trim()));
            proyek.setNamaProyek(txtNamaProyek.getText().trim());
            proyek.setLokasi(txtLokasi.getText().trim());
            proyek.setTanggalMulai(txtTanggalMulai.getText().trim());
            proyek.setTanggalSelesai(txtTanggalSelesai.getText().trim());
            
            Divisi divisi = new Divisi();
            divisi.setIdDivisi(Integer.parseInt(txtIdDivisi.getText().trim()));
            proyek.setDivisi(divisi);

            controller.ubah(proyek);
            bersihForm();
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID harus angka!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void hapusData() {
        try {
            if (txtIdProyek.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus dari tabel!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, 
                "Yakin hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                int id = Integer.parseInt(txtIdProyek.getText().trim());
                controller.hapus(id);
                bersihForm();
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID harus angka!");
        }
    }

    private void bersihForm() {
        txtIdProyek.setText("");
        txtNamaProyek.setText("");
        txtLokasi.setText("");
        txtTanggalMulai.setText("");
        txtTanggalSelesai.setText("");
        txtIdDivisi.setText("");
        table.clearSelection();
    }

    private void selectRowData(int row) {
        txtIdProyek.setText(model.getValueAt(row, 0).toString());
        txtNamaProyek.setText(model.getValueAt(row, 1).toString());
        txtLokasi.setText(model.getValueAt(row, 2).toString());
        txtTanggalMulai.setText(model.getValueAt(row, 3).toString());
        txtTanggalSelesai.setText(model.getValueAt(row, 4).toString());
        txtIdDivisi.setText(model.getValueAt(row, 5).toString());
    }

    public void showProyek(List<Proyek> list) {
        model.setRowCount(0);
        for (Proyek p : list) {
            model.addRow(new Object[]{
                p.getIdProyek(),
                p.getNamaProyek(),
                p.getLokasi(),
                p.getTanggalMulai(),
                p.getTanggalSelesai(),
                p.getDivisi().getIdDivisi()
            });
        }
    }
}