package com.bayzdelivery.model.dto.request;

import com.bayzdelivery.model.entity.Person;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public class CreateNewDeliveryRequest extends BaseRequest{
    Instant startTime;

    @Column(name = "end_time")
    Instant endTime;

    @Column(name = "distance")
    Long distance;

    @Column(name = "price")
    Long price;

    @Column(name = "commission")
    Long commission;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "delivery_man_id", referencedColumnName = "id", nullable = false)
    Person deliveryMan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", referencedColumnName = "id", nullable = false)
    Person customer;
}
