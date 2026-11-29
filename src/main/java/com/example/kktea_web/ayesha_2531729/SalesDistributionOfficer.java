package com.example.kktea_web.ayesha_2531729;

import java.time.LocalDate;

public class SalesDistributionOfficer extends Employee {

    public SalesDistributionOfficer(String userID, String password, String name, String email, LocalDate dob, double basicSalary) {
        super(userID, password, name, email, dob, "Sales & Distribution", basicSalary);
    }

    @Override
    public String getRole() {
        return "Sales & Distribution Officer";
    }

    @Override
    public String getDashboardFxml() {
        return "U6_KKTEA_SalesDistributionDashboardView.fxml";
    }
}