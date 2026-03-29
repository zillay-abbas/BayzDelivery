package com.bayzdelivery.repositories;

import com.bayzdelivery.model.entity.Delivery;
import com.bayzdelivery.model.entity.Person;
import com.bayzdelivery.model.enums.DeliveryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    boolean existsByDeliveryManAndStatus(Person deliveryMan, DeliveryStatus deliveryStatus);

}
