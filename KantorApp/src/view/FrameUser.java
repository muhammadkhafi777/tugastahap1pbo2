package view;

import dao.UserDAO;
import model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;

public class FrameUser extends JFrame {

    private JTable tabelUser;
    private JTextField txtUsername, txtPassword, txtRole, txtId;
    private JButton btnSimpan, btnUbah, btnHapus, btnBersihkan;

    private UserDAO dao;

    public FrameUser() {
        setTitle("Data User");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        dao = new UserDAO();

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(120, 20, 150, 25);
        txtId.setEditable(false);
        add(txtId);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(20, 50, 100, 25);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(120, 50, 150, 25);
        add(txtUsername);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(20, 80, 100, 25);
        add(lblPassword);

        txtPassword = new JTextField();
        txtPassword.setBounds(120, 80, 150, 25);
        add(txtPassword);

        JLabel lblRole = new JLabel("Role");
        lblRole.setBounds(20, 110, 100, 25);
        add(lblRole);

        txtRole = new JTextField();
        txtRole.setBounds(120, 110, 150, 25);
        add(txtRole);

        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(300, 20, 100, 25);
        add(btnSimpan);

        btnUbah = new JButton("Ubah");
        btnUbah.setBounds(300, 50, 100, 25);
        add(btnUbah);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(300, 80, 100, 25);
        add(btnHapus);

        btnBersihkan = new JButton("Bersihkan");
        btnBersihkan.setBounds(300, 110, 100, 25);
        add(btnBersihkan);

        tabelUser = new JTable();
        JScrollPane scroll = new JScrollPane(tabelUser);
        scroll.setBounds(20, 150, 650, 200);
        add(scroll);

        tampilData();

        // ========== EVENT ==========
        btnSimpan.addActionListener(e -> simpanUser());
        btnUbah.addActionListener(e -> ubahUser());
        btnHapus.addActionListener(e -> hapusUser());
        btnBersihkan.addActionListener(e -> bersihkanForm());

        tabelUser.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tabelUser.getSelectedRow();
                if (row >= 0) {
                    txtId.setText(tabelUser.getValueAt(row, 0).toString());
                    txtUsername.setText(tabelUser.getValueAt(row, 1).toString());
                    txtPassword.setText(tabelUser.getValueAt(row, 2).toString());
                    txtRole.setText(tabelUser.getValueAt(row, 3).toString());
                }
            }
        });
    }

    private void tampilData() {
        try {
            List<User> list = dao.getAll();
            String[] header = {"ID", "Username", "Password", "Role"};
            DefaultTableModel model = new DefaultTableModel(header, 0);
            for (User u : list) {
                Object[] row = {u.getIdUser(), u.getUsername(), u.getPassword(), u.getRole()};
                model.addRow(row);
            }
            tabelUser.setModel(model);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error tampil data: " + ex.getMessage());
        }
    }

    private void simpanUser() {
        try {
            User u = new User();
            u.setUsername(txtUsername.getText());
            u.setPassword(txtPassword.getText());
            u.setRole(txtRole.getText());
            dao.insert(u);
            JOptionPane.showMessageDialog(this, "User berhasil disimpan!");
            tampilData(); // update tabel otomatis
            bersihkanForm();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error simpan: " + ex.getMessage());
        }
    }

    private void ubahUser() {
        try {
            if (txtId.getText().isEmpty()) return;
            User u = new User();
            u.setIdUser(Integer.parseInt(txtId.getText()));
            u.setUsername(txtUsername.getText());
            u.setPassword(txtPassword.getText());
            u.setRole(txtRole.getText());
            dao.update(u);
            JOptionPane.showMessageDialog(this, "User berhasil diubah!");
            tampilData();
            bersihkanForm();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error ubah: " + ex.getMessage());
        }
    }

    private void hapusUser() {
        try {
            if (txtId.getText().isEmpty()) return;
            int konfirmasi = JOptionPane.showConfirmDialog(this, "Hapus user ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (konfirmasi == JOptionPane.YES_OPTION) {
                dao.delete(Integer.parseInt(txtId.getText()));
                JOptionPane.showMessageDialog(this, "User berhasil dihapus!");
                tampilData();
                bersihkanForm();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error hapus: " + ex.getMessage());
        }
    }

    private void bersihkanForm() {
        txtId.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtRole.setText("");
        tabelUser.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrameUser().setVisible(true));
    }

    public void showUser(List<User> list) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
