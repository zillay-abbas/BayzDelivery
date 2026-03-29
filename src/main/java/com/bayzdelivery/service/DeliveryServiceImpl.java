package com.bayzdelivery.service;

import java.time.Instant;
import java.util.Optional;

import com.bayzdelivery.model.dto.request.CreateNewDeliveryRequest;
import com.bayzdelivery.model.dto.response.BaseResponse;
import com.bayzdelivery.model.entity.Person;
import com.bayzdelivery.model.enums.DeliveryStatus;
import com.bayzdelivery.model.enums.ResponseCode;
import com.bayzdelivery.model.enums.ResponseMessage;
import com.bayzdelivery.repositories.DeliveryRepository;
import com.bayzdelivery.model.entity.Delivery;
import com.bayzdelivery.repositories.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeliveryServiceImpl implements DeliveryService {

  @Autowired
  DeliveryRepository deliveryRepository;

  @Autowired
  PersonRepository personRepository;

  public BaseResponse save(CreateNewDeliveryRequest request) {
    BaseResponse response = new BaseResponse();

    Person deliveryMan = personRepository.findById(request.getDeliveryManId())
            .orElseThrow(() -> new RuntimeException("Delivery man not found"));

    boolean hasOngoingDelivery = deliveryRepository.existsByDeliveryManAndStatus(
            deliveryMan, DeliveryStatus.IN_PROGRESS
    );

    if (hasOngoingDelivery) {
      response.setResponseCode(ResponseCode.DELIVERY_MAN_BUSY);
      response.setResponseMessage(ResponseMessage.DELIVERY_MAN_BUSY);
      response.setData("");
      return response;
    }

    long commission = calculateCommission(request.getDistance(), request.getPrice());

    Delivery deliveryEntity = new Delivery();
    deliveryEntity.setStartTime(Instant.now());
    deliveryEntity.setDistance(request.getDistance());
    deliveryEntity.setPrice(request.getPrice());
    deliveryEntity.setStatus(DeliveryStatus.PLACED);
    deliveryEntity.setCommission(commission);

    Delivery delivery = deliveryRepository.save(deliveryEntity);
    response.setResponseCode(ResponseCode.SUCCESS);
    response.setResponseMessage(ResponseMessage.SUCCESS);
    response.setData(delivery);
    return response;
  }

  public BaseResponse findById(Long deliveryId) {
    BaseResponse response = new BaseResponse();

    Optional<Delivery> optionalDelivery = deliveryRepository.findById(deliveryId);
    if (optionalDelivery.isPresent()) {
      response.setResponseCode(ResponseCode.SUCCESS);
      response.setResponseMessage(ResponseMessage.SUCCESS);
      response.setData(optionalDelivery.get());
    } else  {
      response.setResponseCode(ResponseCode.NOT_FOUND);
      response.setResponseMessage(ResponseMessage.NOT_FOUND);
      response.setData("");
    }
    return response;
  }

  private Long calculateCommission(Long distance, Long price) {
    if (price != null && distance != null) {
      return Math.round(price * 0.05 + distance * 0.5);
    }
    return 0L;
  }
}
