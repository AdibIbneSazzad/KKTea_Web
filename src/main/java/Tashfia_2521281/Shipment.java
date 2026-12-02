package Tashfia_2521281;

import java.io.Serializable;

public class Shipment implements Serializable {
    private Integer shipmentID;
    private String CurrentStatus;
    private String ReasonForHold;

    public Shipment(Integer shipmentID, String currentStatus, String reasonForHold) {
        this.shipmentID = shipmentID;
        CurrentStatus = currentStatus;
        ReasonForHold = reasonForHold;
    }
}
