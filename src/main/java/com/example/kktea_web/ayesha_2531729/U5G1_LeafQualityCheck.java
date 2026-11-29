package com.example.kktea_web.ayesha_2531729;

import java.io.Serializable;
import java.time.LocalDate;

public class U5G1_LeafQualityCheck implements Serializable {
    private static final long serialVersionUID = 1L;
    private String lotNo, gardenSection, calculatedGrade, officerName;
    private double weightKg;
    private float fineLeafPct;
    private LocalDate checkDate;
    private int officerId;

    public U5G1_LeafQualityCheck(String lotNo, String gardenSection, double weightKg,
                                 float fineLeafPct, String manualGrade, LocalDate checkDate, Employee officer) {
        this.lotNo = lotNo;
        this.gardenSection = gardenSection;
        this.weightKg = weightKg;
        this.fineLeafPct = fineLeafPct;
        this.checkDate = (checkDate != null) ? checkDate : LocalDate.now();
        this.calculatedGrade = (manualGrade != null && !manualGrade.trim().isEmpty())
                ? manualGrade.trim()
                : computeGrade(fineLeafPct);
        this.officerId = (officer != null) ? officer.getUserId() : 0;
        this.officerName = (officer != null) ? officer.getFullName() : "Unassigned";
    }

    public String computeGrade(float fineLeafPct) {
        if (fineLeafPct >= 70.0f) return "Grade A";
        else if (fineLeafPct >= 50.0f) return "Grade B";
        else return "Grade C";
    }

    public String toTextReportLine() {
        return String.format("Lot: %s | Section: %s | Weight: %.2f kg | Fine Leaf: %.1f%% | Grade: %s | Date: %s | By: %s",
                lotNo, gardenSection, weightKg, fineLeafPct, calculatedGrade, checkDate, officerName);
    }

    public String getLotNo() { return lotNo; }
    public String getGardenSection() { return gardenSection; }
    public double getWeightKg() { return weightKg; }
    public float getFineLeafPct() { return fineLeafPct; }
    public String getCalculatedGrade() { return calculatedGrade; }
    public LocalDate getCheckDate() { return checkDate; }
}