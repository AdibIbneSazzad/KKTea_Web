package Tashfia_2521281;
import java.io.Serializable;

public class LeafLots implements Serializable {
    private Integer IncomingLeafLots;
    private Integer CollectedWeight;
    private Integer ReceivedWeight;
    private String ReceivingTime;

    public LeafLots(Integer incomingLeafLots, Integer collectedWeight, Integer receiveWeight, String receiveTime) {
        IncomingLeafLots= incomingLeafLots;
        CollectedWeight = collectedWeight;
        ReceivedWeight = receiveWeight;
        ReceivingTime = receiveTime;

    }

    public Integer getIncomingLeafLots() {
        return IncomingLeafLots;
    }

    public void setIncomingLeafLots(Integer incomingLeafLots) {
        IncomingLeafLots = incomingLeafLots;
    }

    public Integer getCollectedWeight() {
        return CollectedWeight;
    }

    public void setCollectedWeight(Integer collectedWeight) {
        CollectedWeight = collectedWeight;
    }

    public Integer getReceivedWeight() {
        return ReceivedWeight;
    }

    public void setReceivedWeight(Integer receivedWeight) {
        ReceivedWeight = receivedWeight;
    }

    public String getReceivingTime() {
        return ReceivingTime;
    }

    public void setReceivingTime(String receivingTime) {
        ReceivingTime = receivingTime;
    }
}
