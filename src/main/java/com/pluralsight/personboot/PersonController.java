package com.pluralsight.personboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class PersonController {

    PersonRepository repository;

    @Autowired
    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/persons")
    public List<Person> getAllPeople() {
        return this.repository.findAll();
    }

    @GetMapping("/api/persons/{id}")
    public Person getPersonById(@PathVariable Long id) {

        Optional<Person> optionalPerson = this.repository.findById(id);

        if (optionalPerson.isPresent()) {
            return optionalPerson.get();
        }
        else {
            return null;
        }
    }

    @PostMapping("/api/persons")
    public Person createPerson(@RequestBody Person person) {
        return this.repository.save(person);
    }

    @DeleteMapping("/api/persons/{id}")
    public ResponseEntity<Void> deletePersonById(@PathVariable Long id) {
        this.repository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
