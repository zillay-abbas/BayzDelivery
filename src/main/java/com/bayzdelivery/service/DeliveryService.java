package com.bayzdelivery.service;

import com.bayzdelivery.model.dto.request.CreateNewDeliveryRequest;
import com.bayzdelivery.model.dto.response.BaseResponse;
import com.bayzdelivery.model.entity.Delivery;

public interface DeliveryService {

  public BaseResponse save(CreateNewDeliveryRequest delivery);

  public BaseResponse findById(Long deliveryId);
}
