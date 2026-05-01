package factorysystem;

import javax.swing.*;

public class WorkerDashboard extends JFrame {

    public WorkerDashboard(Worker worker) {
        setTitle("Worker Dashboard");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton profileBtn = new JButton("View Profile");
        JButton salaryBtn = new JButton("View Salary Slip");
        JButton passBtn = new JButton("Change Password");
        JButton backBtn = new JButton("Back to Main Menu");

        profileBtn.addActionListener(e -> {
            String profile = "ID: " + worker.getId() +
                    "\nName: " + worker.getName() +
                    "\nDepartment: " + worker.getDepartment() +
                    "\nDesignation: " + worker.getDesignation();

            JOptionPane.showMessageDialog(this, profile);
        });

        salaryBtn.addActionListener(e -> {
            String slip = "Worker: " + worker.getName() +
                    "\nBase Salary: " + worker.getBaseSalary() +
                    "\nFinal Salary: " + worker.calculateSalary();

            JOptionPane.showMessageDialog(this, slip);
        });

        passBtn.addActionListener(e -> {
            String newPass = JOptionPane.showInputDialog("Enter New Password:");
            worker.setPassword(newPass);

            JOptionPane.showMessageDialog(this, "Password Changed!");
        });

        backBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        JPanel panel = new JPanel();
        panel.add(profileBtn);
        panel.add(salaryBtn);
        panel.add(passBtn);
        panel.add(backBtn);

        add(panel);
        setVisible(true);
    }
}