package com.bayzdelivery.service;

import java.util.List;

import com.bayzdelivery.model.dto.request.RegisterPersonRequest;
import com.bayzdelivery.model.dto.response.BaseResponse;
import com.bayzdelivery.model.entity.Person;

public interface PersonService {
  public BaseResponse getAll();

  public BaseResponse save(RegisterPersonRequest request);

  public BaseResponse findById(Long personId);

}
