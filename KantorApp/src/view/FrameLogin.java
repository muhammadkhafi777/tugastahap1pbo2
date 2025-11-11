package view;

import controller.LoginController;
import javax.swing.*;

public class FrameLogin extends JFrame {
    private final JTextField txtUsername;
    private final JPasswordField txtPassword;
    private final JButton btnLogin;
    private final JButton btnBatal;

    public FrameLogin() {
        setTitle("Login Sistem");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(20, 20, 100, 25);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(120, 20, 180, 25);
        add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(20, 60, 100, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(120, 60, 180, 25);
        add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(50, 110, 100, 30);
        add(btnLogin);

        btnBatal = new JButton("Batal");
        btnBatal.setBounds(180, 110, 100, 30);
        add(btnBatal);

        // Action Button
        btnLogin.addActionListener(e -> login());
        btnBatal.addActionListener(e -> System.exit(0));
    }

    private void login() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan password harus diisi!");
            return;
        }

        // Panggil method login yang mengembalikan array [status, role]
        String[] loginResult = LoginController.login(username, password);
        boolean berhasil = Boolean.parseBoolean(loginResult[0]);
        String role = loginResult[1];

        if (berhasil) {
            JOptionPane.showMessageDialog(this, "Login berhasil!\nRole: " + role);
            this.dispose();
            // Buka dashboard dengan username dan role
            new FrameDashboard(username, role).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Username atau password salah!");
        }
    }

    // Main method untuk testing
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrameLogin().setVisible(true));
    }
}