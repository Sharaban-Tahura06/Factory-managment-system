package factorysystem;

import javax.swing.*;
import java.util.ArrayList;

public class WorkerLoginFrame extends JFrame {

    public WorkerLoginFrame() {
        ArrayList<Worker> workers = FileManager.loadWorkers();

        String idStr = JOptionPane.showInputDialog("Enter Worker ID:");
        String password = JOptionPane.showInputDialog("Enter Password:");

        int id = Integer.parseInt(idStr);

        for (Worker w : workers) {
            if (w.getId() == id && w.getPassword().equals(password)) {
                new WorkerDashboard(w);
                dispose();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Invalid Worker Credentials");
        new LoginFrame();
    }
}