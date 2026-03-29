package com.bayzdelivery.service;

import com.bayzdelivery.model.dto.request.CreateNewDeliveryRequest;
import com.bayzdelivery.model.dto.request.GetTopDeliveryRequest;
import com.bayzdelivery.model.dto.response.BaseResponse;
import com.bayzdelivery.model.entity.Delivery;

public interface DeliveryService {

  public BaseResponse save(CreateNewDeliveryRequest request);

  public BaseResponse findById(Long deliveryId);

  public BaseResponse getTopDeliveryMenByCommission(GetTopDeliveryRequest request);
}
