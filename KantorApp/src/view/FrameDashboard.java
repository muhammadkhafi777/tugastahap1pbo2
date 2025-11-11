package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FrameDashboard extends JFrame {

    private JPanel panelMenu, panelKonten;
    private JButton btnPegawai, btnDivisi, btnProyek, btnKehadiran, btnUser, btnLogout;
    private JLabel lblJudul;


    public FrameDashboard(String username, String role) {

        setTitle("Dashboard - Sistem Pengolahan Data Pegawai");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setResizable(false);

        // === Panel Menu Kiri ===
        panelMenu = new JPanel();
        panelMenu.setBackground(new Color(33, 45, 62));
        panelMenu.setPreferredSize(new Dimension(220, getHeight()));
        panelMenu.setLayout(new GridLayout(9, 1, 10, 10));
        panelMenu.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        lblJudul = new JLabel("MENU UTAMA", SwingConstants.CENTER);
        lblJudul.setForeground(Color.WHITE);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));

        btnPegawai = new JButton("Data Pegawai");
        btnDivisi = new JButton("Data Divisi");
        btnProyek = new JButton("Data Proyek");
        btnKehadiran = new JButton("Data Kehadiran");
        btnUser = new JButton("Data User");
        btnLogout = new JButton("Logout");

        // === Gaya Tombol ===
        JButton[] btns = {btnPegawai, btnDivisi, btnProyek, btnKehadiran, btnUser, btnLogout};
        for (JButton b : btns) {
            b.setFocusPainted(false);
            b.setBackground(new Color(44, 62, 80));
            b.setForeground(Color.WHITE);
            b.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            b.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

            // Tambahkan efek hover
            b.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    b.setBackground(new Color(52, 73, 94));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    b.setBackground(new Color(44, 62, 80));
                }
            });
        }

        // Tambahkan semua ke panelMenu
        panelMenu.add(lblJudul);
        panelMenu.add(btnPegawai);
        panelMenu.add(btnDivisi);
        panelMenu.add(btnProyek);
        panelMenu.add(btnKehadiran);
        panelMenu.add(btnUser);
        panelMenu.add(new JLabel()); // spacer
        panelMenu.add(btnLogout);

        // === Panel Konten (Kanan) ===
        panelKonten = new JPanel(new BorderLayout());
        JLabel lblWelcome = new JLabel(
            "Selamat Datang, " + username + " (" + (role != null ? role : "User") + ")",
            SwingConstants.CENTER
        );
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblWelcome.setForeground(new Color(33, 45, 62));

        panelKonten.add(lblWelcome, BorderLayout.CENTER);

        add(panelMenu, BorderLayout.WEST);
        add(panelKonten, BorderLayout.CENTER);

        // === Aksi Tombol ===
        btnPegawai.addActionListener(e -> bukaFrame(new FramePegawai()));
        btnDivisi.addActionListener(e -> bukaFrame(new FrameDivisi()));
        btnProyek.addActionListener(e -> bukaFrame(new FrameProyek()));
        btnKehadiran.addActionListener(e -> bukaFrame(new FrameKehadiran()));
        btnUser.addActionListener(e -> bukaFrame(new FrameUser()));

        btnLogout.addActionListener(e -> {
            int konfirmasi = JOptionPane.showConfirmDialog(this,
                    "Apakah Anda yakin ingin logout?",
                    "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
            if (konfirmasi == JOptionPane.YES_OPTION) {
                dispose();
                new FrameLogin().setVisible(true);
            }
        });
    }

    // Constructor tanpa parameter untuk kompatibilitas
    public FrameDashboard() {
        this("Guest", "User"); // Default values
    }

    // Method buka frame tujuan
    private void bukaFrame(JFrame frameTujuan) {
        frameTujuan.setVisible(true);
        frameTujuan.setLocationRelativeTo(this);
    }

    // Jika ingin dijalankan langsung (tanpa login)
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FrameDashboard("Admin", "Administrator").setVisible(true);
        });
    }
}