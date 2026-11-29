package com.example.kktea_web.ayesha_2531729;

import java.io.Serializable;

public class U5G6_LotHoldStatus implements Serializable {
    private static final long serialVersionUID = 1L;
    private String lotId;
    private boolean approved;
    private boolean onHold;

    public U5G6_LotHoldStatus(String lotId, boolean approved, boolean onHold) {
        this.lotId = lotId;
        this.approved = approved;
        this.onHold = onHold;
    }

    public String getLotId() { return lotId; }
    public boolean isApproved() { return approved; }
    public boolean isOnHold() { return onHold; }
}