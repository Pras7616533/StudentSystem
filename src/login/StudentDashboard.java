package login;

import javax.swing.*;

public class StudentDashboard extends JFrame {

    public StudentDashboard() {

        setTitle("Student Dashboard");
        setSize(400,300);
        setLocationRelativeTo(null);

        JLabel lbl = new JLabel("Welcome Student", JLabel.CENTER);

        add(lbl);

        setVisible(true);
    }
}
