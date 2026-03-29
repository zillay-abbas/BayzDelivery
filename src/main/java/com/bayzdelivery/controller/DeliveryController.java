package com.bayzdelivery.controller;

import com.bayzdelivery.model.dto.request.CreateNewDeliveryRequest;
import com.bayzdelivery.model.dto.response.BaseResponse;
import com.bayzdelivery.model.entity.Delivery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.bayzdelivery.service.DeliveryService;

@RestController
@RequestMapping("/api")
public class DeliveryController {

  @Autowired
  DeliveryService deliveryService;

  @PostMapping(path ="/v1/delivery")
  public BaseResponse createNewDelivery(@RequestBody CreateNewDeliveryRequest delivery) {
    return deliveryService.save(delivery);
  }

  @GetMapping(path = "/v1/delivery/{delivery-id}")
  public BaseResponse getDeliveryById(@PathVariable(name="delivery-id",required=true)Long deliveryId){
    return deliveryService.findById(deliveryId);
  }
}
