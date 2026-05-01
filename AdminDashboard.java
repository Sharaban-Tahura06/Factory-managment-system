package factorysystem;

import javax.swing.*;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class AdminDashboard extends JFrame {
    ArrayList<Worker> workers;

    public AdminDashboard() {
        workers = FileManager.loadWorkers();

        setTitle("Admin Dashboard");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton addBtn = new JButton("Add Worker");
        JButton listBtn = new JButton("List Workers");
        JButton searchBtn = new JButton("Search Worker");
        JButton updateBtn = new JButton("Update Worker");
        JButton deleteBtn = new JButton("Delete Worker");
        JButton salaryBtn = new JButton("Export Salary Slip");
        JButton backBtn = new JButton("Back to Main Menu");

        addBtn.addActionListener(e -> addWorker());
        listBtn.addActionListener(e -> listWorkers());
        searchBtn.addActionListener(e -> searchWorker());
        updateBtn.addActionListener(e -> updateWorker());
        deleteBtn.addActionListener(e -> deleteWorker());
        salaryBtn.addActionListener(e -> exportSalarySlip());
        backBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        JPanel panel = new JPanel();
        panel.add(addBtn);
        panel.add(listBtn);
        panel.add(searchBtn);
        panel.add(updateBtn);
        panel.add(deleteBtn);
        panel.add(salaryBtn);
        panel.add(backBtn);

        add(panel);
        setVisible(true);
    }

    private void addWorker() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Worker ID:"));

        for (Worker w : workers) {
            if (w.getId() == id) {
                JOptionPane.showMessageDialog(this, "Worker ID already exists!");
                return;
            }
        }

        String name = JOptionPane.showInputDialog("Name:");
        int age = Integer.parseInt(JOptionPane.showInputDialog("Age:"));
        String contact = JOptionPane.showInputDialog("Contact:");
        String dept = JOptionPane.showInputDialog("Department:");
        String desg = JOptionPane.showInputDialog("Designation:");
        String shift = JOptionPane.showInputDialog("Shift:");
        double salary = Double.parseDouble(JOptionPane.showInputDialog("Base Salary:"));
        double otRate = Double.parseDouble(JOptionPane.showInputDialog("Overtime Rate:"));
        int attendance = Integer.parseInt(JOptionPane.showInputDialog("Attendance Days:"));
        int leave = Integer.parseInt(JOptionPane.showInputDialog("Leave Days:"));
        double otHours = Double.parseDouble(JOptionPane.showInputDialog("Overtime Hours:"));
        int rating = Integer.parseInt(JOptionPane.showInputDialog("Performance Rating:"));
        String password = JOptionPane.showInputDialog("Password:");

        Worker worker = new Worker(id, name, age, contact, dept, desg, shift,
                salary, otRate, attendance, leave, otHours, rating, password);

        workers.add(worker);
        FileManager.saveWorkers(workers);

        JOptionPane.showMessageDialog(this, "Worker Added Successfully!");
    }

    private void listWorkers() {
        StringBuilder sb = new StringBuilder();
        for (Worker w : workers) {
            sb.append(w.getId()).append(" - ").append(w.getName())
              .append(" - ").append(w.getDepartment()).append("\n");
        }

        JTextArea area = new JTextArea(sb.toString());
        JOptionPane.showMessageDialog(this, new JScrollPane(area));
    }

    private void searchWorker() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Worker ID:"));

        for (Worker w : workers) {
            if (w.getId() == id) {
                JOptionPane.showMessageDialog(this,
                        "ID: " + w.getId() +
                        "\nName: " + w.getName() +
                        "\nDepartment: " + w.getDepartment() +
                        "\nDesignation: " + w.getDesignation() +
                        "\nSalary: " + w.getBaseSalary());
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Worker Not Found!");
    }

    private void updateWorker() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Worker ID to Update:"));

        for (Worker w : workers) {
            if (w.getId() == id) {
                String newName = JOptionPane.showInputDialog("New Name:", w.getName());
                String newDept = JOptionPane.showInputDialog("New Department:", w.getDepartment());

                workers.remove(w);

                Worker updated = new Worker(
                        w.getId(),
                        newName,
                        w.getAge(),
                        w.getContact(),
                        newDept,
                        w.getDesignation(),
                        w.getShift(),
                        w.getBaseSalary(),
                        w.getOvertimeRate(),
                        w.getAttendanceDays(),
                        w.getLeaveDays(),
                        w.getOvertimeHours(),
                        w.getPerformanceRating(),
                        w.getPassword()
                );

                workers.add(updated);
                FileManager.saveWorkers(workers);

                JOptionPane.showMessageDialog(this, "Worker Updated!");
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Worker Not Found!");
    }

    private void deleteWorker() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Worker ID to Delete:"));

        for (Worker w : workers) {
            if (w.getId() == id) {
                workers.remove(w);
                FileManager.saveWorkers(workers);
                JOptionPane.showMessageDialog(this, "Worker Deleted!");
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Worker Not Found!");
    }

    private void exportSalarySlip() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Worker ID:"));

        for (Worker w : workers) {
            if (w.getId() == id) {
                try {
                    String fileName = "salaryslip_" + id + ".txt";

                    FileWriter writer = new FileWriter(fileName);

                    writer.write("===== SALARY SLIP =====\n");
                    writer.write("Worker ID: " + w.getId() + "\n");
                    writer.write("Name: " + w.getName() + "\n");
                    writer.write("Department: " + w.getDepartment() + "\n");
                    writer.write("Designation: " + w.getDesignation() + "\n");
                    writer.write("Base Salary: " + w.getBaseSalary() + "\n");
                    writer.write("Final Salary: " + w.calculateSalary() + "\n");

                    writer.close();

                    JOptionPane.showMessageDialog(this,
                            "Salary Slip Exported as " + fileName);
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(this, "Export Failed!");
                }
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Worker Not Found!");
    }
}