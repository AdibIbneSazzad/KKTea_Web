package com.example.kktea_web.ayesha_2531729;

import java.io.Serializable;

public class U6G2_CarrierAssignment implements Serializable {
    private static final long serialVersionUID = 1L;
    private String teaGrade;
    private String carrier;

    public U6G2_CarrierAssignment(String teaGrade, String carrier) {
        this.teaGrade = teaGrade;
        this.carrier = carrier;
    }

    public String getTeaGrade() { return teaGrade; }
    public String getCarrier() { return carrier; }
}
