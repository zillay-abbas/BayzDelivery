package com.bayzdelivery.model.dto.request;


public class CreateNewDeliveryRequest extends BaseRequest{
    private Long distance;
    private Long price;
    private Long deliveryManId;
    private Long customerId;

    public Long getDistance() {
        return distance;
    }

    public void setDistance(Long distance) {
        this.distance = distance;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Long getDeliveryManId() {
        return deliveryManId;
    }

    public void setDeliveryManId(Long deliveryManId) {
        this.deliveryManId = deliveryManId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    @Override
    public String toString() {
        return "CreateNewDeliveryRequest{" +
                "distance=" + distance +
                ", price=" + price +
                ", deliveryManId=" + deliveryManId +
                ", customerId=" + customerId +
                '}';
    }
}
