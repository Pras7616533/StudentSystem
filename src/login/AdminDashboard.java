package login;

import javax.swing.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {

        setTitle("Admin Dashboard");
        setSize(400,300);
        setLocationRelativeTo(null);

        JLabel lbl = new JLabel("Welcome Admin", JLabel.CENTER);

        add(lbl);

        setVisible(true);
    }
}
