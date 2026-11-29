package com.example.kktea_web.ayesha_2531729;

import java.io.Serializable;
import java.time.LocalDate;

public class U5G5_HygieneAudit implements Serializable {
    private static final long serialVersionUID = 1L;
    private String unitId;
    private String inspectorName;
    private LocalDate auditDate;

    public U5G5_HygieneAudit(String unitId, String inspectorName, LocalDate auditDate) {
        this.unitId = unitId;
        this.inspectorName = inspectorName;
        this.auditDate = auditDate;
    }

    public String getUnitId() { return unitId; }
    public String getInspectorName() { return inspectorName; }
    public LocalDate getAuditDate() { return auditDate; }
}