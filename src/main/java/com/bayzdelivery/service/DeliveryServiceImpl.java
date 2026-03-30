package com.bayzdelivery.service;

import java.time.Instant;
import java.util.List;

import com.bayzdelivery.exceptions.custom.BadRequestException;
import com.bayzdelivery.exceptions.custom.NotFoundException;
import com.bayzdelivery.model.dto.request.CreateNewDeliveryRequest;
import com.bayzdelivery.model.dto.request.GetTopDeliveryRequest;
import com.bayzdelivery.model.dto.response.BaseResponse;
import com.bayzdelivery.model.dto.response.TopDeliveryManData;
import com.bayzdelivery.model.entity.Person;
import com.bayzdelivery.model.enums.ResponseCode;
import com.bayzdelivery.model.enums.ResponseMessage;
import com.bayzdelivery.repositories.DeliveryRepository;
import com.bayzdelivery.model.entity.Delivery;
import com.bayzdelivery.repositories.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Autowired
    DeliveryRepository deliveryRepository;

    @Autowired
    PersonRepository personRepository;

    @Override
    public BaseResponse save(CreateNewDeliveryRequest request) {
        BaseResponse response = new BaseResponse();

        Person deliveryMan = personRepository.findById(request.getDeliveryManId())
                .orElseThrow(() -> new NotFoundException(ResponseCode.INVALID_REQUEST, ResponseMessage.INVALID_REQUEST));

        boolean hasOngoingDelivery = deliveryRepository.existsByDeliveryManAndEndTimeIsNull(deliveryMan);

        if (hasOngoingDelivery) {
            response.setResponseCode(ResponseCode.DELIVERY_MAN_BUSY.getCode());
            response.setResponseMessage(ResponseMessage.DELIVERY_MAN_BUSY.getMessage());
            response.setData("");
            return response;
        }

        long commission = calculateCommission(request.getDistance(), request.getPrice());

        Delivery deliveryEntity = new Delivery();
        deliveryEntity.setStartTime(Instant.now());
        deliveryEntity.setDistance(request.getDistance());
        deliveryEntity.setPrice(request.getPrice());
        deliveryEntity.setCommission(commission);

        Person reqDeliveryMan = new Person();
        reqDeliveryMan.setId(request.getDeliveryManId());
        deliveryEntity.setDeliveryMan(reqDeliveryMan);

        Person customer = new Person();
        customer.setId(request.getCustomerId());
        deliveryEntity.setCustomer(customer);

        Delivery delivery = deliveryRepository.save(deliveryEntity);
        response.setResponseCode(ResponseCode.SUCCESS.getCode());
        response.setResponseMessage(ResponseMessage.SUCCESS.getMessage());
        response.setData(delivery);
        return response;
    }

    @Override
    public BaseResponse findById(Long deliveryId) {
        BaseResponse response = new BaseResponse();

        Delivery delivery = deliveryRepository.findById(deliveryId)
                .orElseThrow(() -> new NotFoundException(ResponseCode.NOT_FOUND, ResponseMessage.DELIVERY_NOT_FOUND));

        response.setResponseCode(ResponseCode.SUCCESS.getCode());
        response.setResponseMessage(ResponseMessage.SUCCESS.getMessage());
        response.setData(delivery);

        return response;
    }

    @Override
    public BaseResponse getTopDeliveryMenByCommission(GetTopDeliveryRequest request) {
        BaseResponse response = new BaseResponse();

        if (request.getStart() == null || request.getEnd() == null) {
            throw new BadRequestException(ResponseCode.BAD_REQUEST, ResponseMessage.BAD_REQUEST);
        }

        if (request.getStart().isAfter(request.getEnd())) {
            throw new BadRequestException(ResponseCode.BAD_REQUEST, ResponseMessage.BAD_REQUEST);
        }

        List<Object[]> results = deliveryRepository.findTopDeliveryMenByCommission(
                request.getStart(), request.getEnd(), PageRequest.of(0, request.getLimit()));

        List<TopDeliveryManData> data = results.stream()
                .map(this::mapToTopDeliveryManData)
                .toList();

        response.setResponseCode(ResponseCode.SUCCESS.getCode());
        response.setResponseMessage(ResponseMessage.SUCCESS.getMessage());
        response.setData(data);

        return response;
    }

    private TopDeliveryManData mapToTopDeliveryManData(Object[] row) {

        Long deliveryManId = (Long) row[0];
        String deliveryManName = (String) row[1];

        Double totalCommission = row[2] != null
                ? ((Number) row[2]).doubleValue()
                : 0.0;

        Double averageCommission = row[3] != null
                ? ((Number) row[3]).doubleValue()
                : 0.0;

        TopDeliveryManData dto = new TopDeliveryManData();
        dto.setDeliveryManId(deliveryManId);
        dto.setDeliveryManName(deliveryManName);
        dto.setTotalCommission(totalCommission);
        dto.setAverageCommission(averageCommission);

        return dto;
    }

    private Long calculateCommission(Long distance, Long price) {
        if (price != null && distance != null) {
            return Math.round(price * 0.05 + distance * 0.5);
        }
        return 0L;
    }
}
