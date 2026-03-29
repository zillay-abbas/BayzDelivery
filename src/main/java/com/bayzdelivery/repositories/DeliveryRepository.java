package com.bayzdelivery.repositories;

import com.bayzdelivery.model.entity.Delivery;
import com.bayzdelivery.model.entity.Person;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    boolean existsByDeliveryManAndEndTimeIsNull(Person deliveryMan);

    @Query("SELECT d.deliveryMan.id, d.deliveryMan.name, SUM(d.commission), AVG(d.commission) " +
            "FROM Delivery d " +
            "WHERE d.startTime >= :startTime AND d.endTime <= :endTime " +
            "GROUP BY d.deliveryMan.id, d.deliveryMan.name ORDER BY SUM(d.commission) DESC")
    List<Object[]> findTopDeliveryMenByCommission(Instant startTime, Instant endTime, Pageable pageable);

    List<Delivery> findByStartTimeBeforeAndEndTimeIsNull(Instant threshold);

}
