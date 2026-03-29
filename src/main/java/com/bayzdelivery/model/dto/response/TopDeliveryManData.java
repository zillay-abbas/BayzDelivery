package com.bayzdelivery.model.dto.response;

public class TopDeliveryManData {
    private Long deliveryManId;
    private String deliveryManName;
    private Double totalCommission;
    private Double averageCommission;

    public TopDeliveryManData() {}

    public TopDeliveryManData(Long deliveryManId,
                              String deliveryManName,
                              Double totalCommission,
                              Double averageCommission) {
        this.deliveryManId = deliveryManId;
        this.deliveryManName = deliveryManName;
        this.totalCommission = totalCommission;
        this.averageCommission = averageCommission;
    }

    public Long getDeliveryManId() {
        return deliveryManId;
    }

    public void setDeliveryManId(Long deliveryManId) {
        this.deliveryManId = deliveryManId;
    }

    public String getDeliveryManName() {
        return deliveryManName;
    }

    public void setDeliveryManName(String deliveryManName) {
        this.deliveryManName = deliveryManName;
    }

    public Double getTotalCommission() {
        return totalCommission;
    }

    public void setTotalCommission(Double totalCommission) {
        this.totalCommission = totalCommission;
    }

    public Double getAverageCommission() {
        return averageCommission;
    }

    public void setAverageCommission(Double averageCommission) {
        this.averageCommission = averageCommission;
    }

    @Override
    public String toString() {
        return "TopDeliveryManResponseData{" +
                "deliveryManId=" + deliveryManId +
                ", deliveryManName='" + deliveryManName + '\'' +
                ", totalCommission=" + totalCommission +
                ", averageCommission=" + averageCommission +
                '}';
    }
}
