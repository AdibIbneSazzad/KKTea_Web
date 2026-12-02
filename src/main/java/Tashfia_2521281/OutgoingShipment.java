package Tashfia_2521281;

import java.time.LocalDate;



public class OutgoingShipment {
    private Integer ShipmentID;
    private String NewStatus, Remarks;
    private String DispatchDate;

    public OutgoingShipment(Integer shipmentID, String newStatus, String remarks, String dispatchDate) {
        ShipmentID = shipmentID;
        NewStatus = newStatus;
        Remarks = remarks;
        DispatchDate = dispatchDate;
    }
}
