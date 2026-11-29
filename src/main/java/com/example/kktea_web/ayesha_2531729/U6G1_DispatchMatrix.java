package com.example.kktea_web.ayesha_2531729;

import java.io.Serializable;
import java.time.LocalDate;

public class U6G1_DispatchMatrix implements Serializable {
    private static final long serialVersionUID = 1L;
    private LocalDate dispatchDate;
    private String warehouse;
    private String teaGrade;

    public U6G1_DispatchMatrix(LocalDate dispatchDate, String warehouse, String teaGrade) {
        this.dispatchDate = dispatchDate;
        this.warehouse = warehouse;
        this.teaGrade = teaGrade;
    }

    public LocalDate getDispatchDate() { return dispatchDate; }
    public String getWarehouse() { return warehouse; }
    public String getTeaGrade() { return teaGrade; }
}
