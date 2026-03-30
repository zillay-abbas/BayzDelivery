package com.bayzdelivery.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.bayzdelivery.model.dto.request.RegisterPersonRequest;
import com.bayzdelivery.model.dto.response.BaseResponse;
import com.bayzdelivery.model.enums.ResponseCode;
import com.bayzdelivery.model.enums.ResponseMessage;
import com.bayzdelivery.repositories.PersonRepository;
import com.bayzdelivery.model.entity.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PersonServiceImpl implements PersonService {

    @Autowired
    PersonRepository personRepository;

    @Override
    public BaseResponse getAll() {
        BaseResponse response = new BaseResponse();

        List<Person> personList = personRepository.findAll();

        response.setData(personList);
        response.setResponseMessage(ResponseMessage.SUCCESS.getMessage());
        response.setResponseCode(ResponseCode.SUCCESS.getCode());
        return response;
    }

    public BaseResponse save(RegisterPersonRequest request) {
        BaseResponse response = new BaseResponse();

        Person personEntity = new Person();
        personEntity.setName(request.getName());
        personEntity.setEmail(request.getEmail());
        personEntity.setRole(request.getRole());
        personEntity.setRegistrationNumber(request.getRegistrationNumber());

        Person person = personRepository.save(personEntity);
        response.setData(person);
        response.setResponseMessage(ResponseMessage.SUCCESS.getMessage());
        response.setResponseCode(ResponseCode.SUCCESS.getCode());
        return response;
    }

    @Override
    public BaseResponse findById(Long personId) {
        BaseResponse response = new BaseResponse();

        Optional<Person> dbPerson = personRepository.findById(personId);

        if(dbPerson.isPresent()) {
            Person person = dbPerson.get();
            response.setData(person);
            response.setResponseMessage(ResponseMessage.SUCCESS.getMessage());
            response.setResponseCode(ResponseCode.SUCCESS.getCode());
        } else {
            response.setResponseCode(ResponseCode.NOT_FOUND.getCode());
            response.setResponseMessage(ResponseMessage.NOT_FOUND.getMessage());
            response.setData("");
        }

        return response;
    }
}
