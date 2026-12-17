package com.pluralsight.personboot;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersonController {

    PersonRepository repository;
    PersonService service;

    @Autowired
    public PersonController(PersonRepository repository, PersonService service) {
        this.repository = repository;
        this.service = service;
    }

    @GetMapping("/api/persons")
    public ResponseEntity<List<Person>> getAllPeople() {
        List<Person> people = this.service.getAllPeople();

        return ResponseEntity.status(HttpStatus.I_AM_A_TEAPOT).body(people);
    }

    @GetMapping("/api/persons/{id}")
    public Person getPersonById(@PathVariable Long id) {
        // TODO: fix status code for not found
        return this.service.getPersonById(id);
    }

    @PostMapping("/api/persons")
    public Person createPerson(@RequestBody Person person) {
        return this.repository.save(person);
    }

    @DeleteMapping("/api/persons/{id}")
    public ResponseEntity<Void> deletePersonById(@PathVariable Long id) {
        this.repository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
//        return ResponseEntity.noContent().build();
    }

    @PutMapping("/api/persons/{id}")
    public ResponseEntity<Person> updatePersonById(@RequestBody Person newPerson,
                                                   @PathVariable Long id) {

        // If they did provide an ID in the new person object, and it
        // doesn't match the ID on the path variable... explode
        if(newPerson.getId() != null) {
            if(!newPerson.getId().equals(id)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
        }

        // If updated person object from body is not complete,
        // also bail, returning BAD_REQUEST (400)
        if(newPerson.getName() == null || newPerson.getAge() == 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Person savedPerson = null;
        try {
            savedPerson = this.service.updatePersonById(newPerson, id);
        }
        catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(savedPerson);
    }

}
