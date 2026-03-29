package com.bayzdelivery.model.entity;

import java.io.Serializable;
import java.time.Instant;

import com.bayzdelivery.model.enums.DeliveryStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "delivery")
public class Delivery implements Serializable{

  private static final long serialVersionUID = 123765351514001L;

  public Delivery() {}

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotNull
  @Column(name = "start_time")
  private Instant startTime;

  @Column(name = "end_time")
  private Instant endTime;

  @Column(name = "distance")
  private Long distance;

  @Column(name = "price")
  private Long price;

  @Column(name = "commission")
  private Long commission;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "delivery_man_id", referencedColumnName = "id", nullable = false)
  private Person deliveryMan;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "customer_id", referencedColumnName = "id", nullable = false)
  private Person customer;

  @Column(name = "status")
  @Enumerated(EnumType.STRING)
  private DeliveryStatus status;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Instant getStartTime() {
    return startTime;
  }

  public void setStartTime(Instant startTime) {
    this.startTime = startTime;
  }

  public Instant getEndTime() {
    return endTime;
  }

  public void setEndTime(Instant endTime) {
    this.endTime = endTime;
  }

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

  public Long getCommission() {
    return commission;
  }

  public void setCommission(Long commission) {
    this.commission = commission;
  }

  public Person getDeliveryMan() {
    return deliveryMan;
  }

  public void setDeliveryMan(Person deliveryMan) {
    this.deliveryMan = deliveryMan;
  }

  public Person getCustomer() {
    return customer;
  }

  public void setCustomer(Person customer) {
    this.customer = customer;
  }

  public DeliveryStatus getStatus() {
    return status;
  }

  public void setStatus(DeliveryStatus status) {
    this.status = status;
  }

  @Override
  public int hashCode() {
    // Use only 'id' for hashCode to ensure stability and avoid issues with mutable fields in JPA entities
    return id != null ? id.hashCode() : 0;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (!(obj instanceof Delivery))
      return false;
    return id != null && id.equals(((Delivery) obj).id);
  }

  @Override
  public String toString() {
    return "Delivery{" +
            "id=" + id +
            ", startTime=" + startTime +
            ", endTime=" + endTime +
            ", distance=" + distance +
            ", price=" + price +
            ", commission=" + commission +
            ", deliveryMan=" + deliveryMan +
            ", customer=" + customer +
            ", status=" + status +
            '}';
  }
}