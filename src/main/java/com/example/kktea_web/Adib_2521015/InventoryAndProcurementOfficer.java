package com.example.kktea_web.Adib_2521015;

import java.io.Serializable;

public class InventoryAndProcurementOfficer implements Serializable {

    private String Item, AdjustmentReason, AdjustmentRemarks;
    private double CountedQuantity;

    private String LowStockItem, Unit, LowStockRemarks;
    private double RequestedQuantity;

    private String LotNo, QuarantineReason, QuarantineNote;

    public InventoryAndProcurementOfficer(String item, String adjustmentReason, String adjustmentRemarks, double countedQuantity, String lowStockItem, String unit, String lowStockRemarks, double requestedQuantity, String lotNo, String quarantineReason, String quarantineNote) {
        Item = item;
        AdjustmentReason = adjustmentReason;
        AdjustmentRemarks = adjustmentRemarks;
        CountedQuantity = countedQuantity;
        LowStockItem = lowStockItem;
        Unit = unit;
        LowStockRemarks = lowStockRemarks;
        RequestedQuantity = requestedQuantity;
        LotNo = lotNo;
        QuarantineReason = quarantineReason;
        QuarantineNote = quarantineNote;
    }

    public String getItem() {
        return Item;
    }

    public void setItem(String item) {
        Item = item;
    }

    public String getAdjustmentReason() {
        return AdjustmentReason;
    }

    public void setAdjustmentReason(String adjustmentReason) {
        AdjustmentReason = adjustmentReason;
    }

    public String getAdjustmentRemarks() {
        return AdjustmentRemarks;
    }

    public void setAdjustmentRemarks(String adjustmentRemarks) {
        AdjustmentRemarks = adjustmentRemarks;
    }

    public double getCountedQuantity() {
        return CountedQuantity;
    }

    public void setCountedQuantity(double countedQuantity) {
        CountedQuantity = countedQuantity;
    }

    public String getLowStockItem() {
        return LowStockItem;
    }

    public void setLowStockItem(String lowStockItem) {
        LowStockItem = lowStockItem;
    }

    public String getUnit() {
        return Unit;
    }

    public void setUnit(String unit) {
        Unit = unit;
    }

    public String getLowStockRemarks() {
        return LowStockRemarks;
    }

    public void setLowStockRemarks(String lowStockRemarks) {
        LowStockRemarks = lowStockRemarks;
    }

    public double getRequestedQuantity() {
        return RequestedQuantity;
    }

    public void setRequestedQuantity(double requestedQuantity) {
        RequestedQuantity = requestedQuantity;
    }

    public String getLotNo() {
        return LotNo;
    }

    public void setLotNo(String lotNo) {
        LotNo = lotNo;
    }

    public String getQuarantineReason() {
        return QuarantineReason;
    }

    public void setQuarantineReason(String quarantineReason) {
        QuarantineReason = quarantineReason;
    }

    public String getQuarantineNote() {
        return QuarantineNote;
    }

    public void setQuarantineNote(String quarantineNote) {
        QuarantineNote = quarantineNote;
    }

    @Override
    public String toString() {
        return "InventoryAndProcurementOfficer{" +
                "Item='" + Item + '\'' +
                ", AdjustmentReason='" + AdjustmentReason + '\'' +
                ", AdjustmentRemarks='" + AdjustmentRemarks + '\'' +
                ", CountedQuantity=" + CountedQuantity +
                ", LowStockItem='" + LowStockItem + '\'' +
                ", Unit='" + Unit + '\'' +
                ", LowStockRemarks='" + LowStockRemarks + '\'' +
                ", RequestedQuantity=" + RequestedQuantity +
                ", LotNo='" + LotNo + '\'' +
                ", QuarantineReason='" + QuarantineReason + '\'' +
                ", QuarantineNote='" + QuarantineNote + '\'' +
                '}';
    }
}
