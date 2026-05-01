package factorysystem;

import java.io.Serializable;

public class Worker implements Serializable {
    private int id;
    private String name;
    private int age;
    private String contact;
    private String department;
    private String designation;
    private String shift;

    private double baseSalary;
    private double overtimeRate;

    private int attendanceDays;
    private int leaveDays;
    private double overtimeHours;
    private int performanceRating;

    private String password;

    public Worker(int id, String name, int age, String contact, String department,
                  String designation, String shift, double baseSalary,
                  double overtimeRate, int attendanceDays, int leaveDays,
                  double overtimeHours, int performanceRating, String password) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.department = department;
        this.designation = designation;
        this.shift = shift;
        this.baseSalary = baseSalary;
        this.overtimeRate = overtimeRate;
        this.attendanceDays = attendanceDays;
        this.leaveDays = leaveDays;
        this.overtimeHours = overtimeHours;
        this.performanceRating = performanceRating;
        this.password = password;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getContact() { return contact; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public String getShift() { return shift; }

    public double getBaseSalary() { return baseSalary; }
    public double getOvertimeRate() { return overtimeRate; }

    public int getAttendanceDays() { return attendanceDays; }
    public int getLeaveDays() { return leaveDays; }
    public double getOvertimeHours() { return overtimeHours; }
    public int getPerformanceRating() { return performanceRating; }

    public String getPassword() { return password; }

    public void setPassword(String password) {
        this.password = password;
    }

    public double calculateSalary() {
        double perDay = baseSalary / 26;
        double overtimePay = overtimeHours * overtimeRate;
        double leaveDeduction = leaveDays * perDay;
        return baseSalary - leaveDeduction + overtimePay;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + department;
    }
}