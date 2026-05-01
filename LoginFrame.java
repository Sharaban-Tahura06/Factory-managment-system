package factorysystem;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Factory Worker Information System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Factory Worker Information System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));

        JButton adminBtn = new JButton("Admin Login");
        JButton workerBtn = new JButton("Worker Login");

        adminBtn.addActionListener(e -> {
            String user = JOptionPane.showInputDialog(this, "Enter Admin Username:");
            String pass = JOptionPane.showInputDialog(this, "Enter Admin Password:");

            if ("admin".equals(user) && "admin123".equals(pass)) {
                new AdminDashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Admin Credentials");
            }
        });

        workerBtn.addActionListener(e -> {
            new WorkerLoginFrame();
            dispose();
        });

        setLayout(new GridLayout(3, 1));
        add(title);
        add(adminBtn);
        add(workerBtn);

        setVisible(true);
    }
}