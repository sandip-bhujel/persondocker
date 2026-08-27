package com.example.persondocker.model;


import com.example.persondocker.controller.Person;
import com.example.persondocker.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PersonsController {

    @Autowired
    private PersonRepository personRepository;

       @GetMapping("/persons")
        public List<Person> getAllpersons() {

       return  personRepository.findAll();

        }
}
