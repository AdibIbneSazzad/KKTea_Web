package com.example.kktea_web.ayesha_2531729;

import java.time.LocalDate;

public class U6G3_ShipmentPostpone {
    private String teaGrade;
    private LocalDate newShipmentDate;

    public U6G3_ShipmentPostpone(String teaGrade, LocalDate newShipmentDate) {
        this.teaGrade = teaGrade;
        this.newShipmentDate = newShipmentDate;
    }

    public String getTeaGrade() {
        return teaGrade;
    }

    public void setTeaGrade(String teaGrade) {
        this.teaGrade = teaGrade;
    }

    public LocalDate getNewShipmentDate() {
        return newShipmentDate;
    }

    public void setNewShipmentDate(LocalDate newShipmentDate) {
        this.newShipmentDate = newShipmentDate;
    }
}