package com.example.kktea_web.ayesha_2531729;

import java.time.LocalDate;

public abstract class Employee extends User {
    protected String department;
    protected double basicSalary;

    public Employee(String userID, String password, String name, String email, LocalDate dob,
                    String department, double basicSalary) {
        super(userID, password, name, email, dob);
        this.department = department;
        this.basicSalary = basicSalary;
    }

    public String getDepartment() { return department; }
    public double getBasicSalary() { return basicSalary; }
}