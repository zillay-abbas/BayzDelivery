package com.bayzdelivery.controller;


import com.bayzdelivery.model.dto.request.RegisterPersonRequest;
import com.bayzdelivery.model.dto.response.BaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.bayzdelivery.service.PersonService;

@RestController
@RequestMapping("/api")
public class PersonController {

  @Autowired
  PersonService personService;

  @PostMapping(path = "/v1/person")
  public BaseResponse register(@RequestBody RegisterPersonRequest request) {
    return personService.save(request);
  }

  @GetMapping(path = "/v1/person")
  public BaseResponse getAllPersons() {
    return personService.getAll();
  }

  @GetMapping(path = "/v1/person/{person-id}")
  public BaseResponse getPersonById(@PathVariable(name="person-id", required=true)Long personId) {
    return personService.findById(personId);
  }

}
