package com.bayzdelivery.jobs;

import com.bayzdelivery.model.entity.Delivery;
import com.bayzdelivery.repositories.DeliveryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class DelayedDeliveryNotifier {

    private static final Logger LOG = LoggerFactory.getLogger(DelayedDeliveryNotifier.class);
    private static final long DELIVERY_TIMEOUT_MINUTES = 45;

    @Autowired
    DeliveryRepository deliveryRepository;

    /**
     *  Use this method for the TASK 3
     *
     * NOTE: This method currently notifies support for all delayed deliveries.
     * If in future the requirement is to notify **only once per delivery**,
     * you could add a column like `isNotified` in the Delivery entity and set it to true
     * after sending the notification. This prevents sending multiple notifications
     * for the same delivery. (Not required for current assignment)
     */
    @Scheduled(fixedDelay = 30000)
    public void checkDelayedDeliveries() {
        Instant threshold = Instant.now().minus(DELIVERY_TIMEOUT_MINUTES, ChronoUnit.SECONDS);
        List<Delivery> delayedDeliveries = deliveryRepository.findByStartTimeBeforeAndEndTimeIsNull(threshold);

        for (Delivery delivery : delayedDeliveries) {
            notifyCustomerSupport(delivery);
        }
    }


    /**
     * This method should be called to notify customer support team
     * It just writes notification on console but it may be email or push notification in real.
     * So that this method should run in an async way.
     */
    @Async
    public void notifyCustomerSupport(Delivery delivery) {
        LOG.info("Customer support team is notified! Delivery ID: {} is delayed (started at: {})",
                delivery.getId(), delivery.getStartTime());
    }
}
