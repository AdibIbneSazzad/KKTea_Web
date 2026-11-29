package com.example.kktea_web.ayesha_2531729;

import java.time.LocalDate;

public class QualityComplianceOfficer extends Employee {

    public QualityComplianceOfficer(String userID, String password, String name, String email, LocalDate dob, double basicSalary) {
        super(userID, password, name, email, dob, "Quality & Compliance", basicSalary);
    }

    @Override
    public String getRole() {
        return "Quality & Compliance Officer";
    }

    @Override
    public String getDashboardFxml() {
        return "U5_KKTEA_QualityComplianceDashboardView.fxml";
    }
}