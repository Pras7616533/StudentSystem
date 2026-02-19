package login;

import database.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginForm extends JFrame {

    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnLogin;

    public LoginForm() {

        setTitle("Student System - Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        // Components
        JLabel lblUser = new JLabel("Username:");
        JLabel lblPass = new JLabel("Password:");

        txtUser = new JTextField();
        txtPass = new JPasswordField();

        btnLogin = new JButton("Login");

        // Add
        panel.add(lblUser);
        panel.add(txtUser);

        panel.add(lblPass);
        panel.add(txtPass);

        panel.add(new JLabel(""));
        panel.add(btnLogin);

        add(panel);

        // Button Action
        btnLogin.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {

        String username = txtUser.getText();
        String password = String.valueOf(txtPass.getPassword());

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String role = rs.getString("role");

                JOptionPane.showMessageDialog(this,
                        "Login Successful!\nRole: " + role);

                openDashboard(role);

                dispose(); // close login window

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Username or Password");

            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void openDashboard(String role) {

        if (role.equals("Admin")) {
            new AdminDashboard();
        }

        else if (role.equals("Teacher")) {
            new TeacherDashboard();
        }

        else if (role.equals("Student")) {
            new StudentDashboard();
        }
    }
}
