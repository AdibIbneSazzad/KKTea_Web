package com.example.kktea_web.ayesha_2531729;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String userID;
    protected String password;
    protected String name;
    protected String email;
    protected LocalDate dob;

    public User(String userID, String password, String name, String email, LocalDate dob) {
        this.userID = userID;
        this.password = password;
        this.name = name;
        this.email = email;
        this.dob = dob;
    }

    public abstract String getRole();
    public abstract String getDashboardFxml();

    public static boolean validateUserID(String id) {
        if (id == null) return false;
        return id.matches("^[a-zA-Z0-9]{5}$");
    }

    public static boolean validatePassword(String pass) {
        if (pass == null) return false;
        return pass.length() >= 4;
    }

    // Standard getters
    public String getUserID() { return userID; }
    public String getPassword() { return password; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public LocalDate getDob() { return dob; }

    // Compatibility getters for existing models/controllers (e.g., U5G1_LeafQualityCheck)
    public int getUserId() {
        try {
            return Integer.parseInt(userID.replaceAll("[^0-9]", ""));
        } catch (Exception e) {
            return 0;
        }
    }

    public String getFullName() {
        return name;
    }
}