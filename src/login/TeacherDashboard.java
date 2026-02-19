package login;

import javax.swing.*;

public class TeacherDashboard extends JFrame {

    public TeacherDashboard() {

        setTitle("Teacher Dashboard");
        setSize(400,300);
        setLocationRelativeTo(null);

        JLabel lbl = new JLabel("Welcome Teacher", JLabel.CENTER);

        add(lbl);

        setVisible(true);
    }
}
