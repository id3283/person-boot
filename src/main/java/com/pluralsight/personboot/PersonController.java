package com.pluralsight.personboot;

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
    public List<Person> getAllPeople() {
        return this.repository.findAll();
    }

    @GetMapping("/api/persons/{id}")
    public Person getPersonById(@PathVariable Long id) {
        return this.repository.findById(id).orElse(null);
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

        // Check if id exists, if not, bail out returning NOT_FOUND (404)
        Person oldPerson = this.repository.findById(id).orElse(null);
        if(oldPerson == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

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

        oldPerson.setAge(newPerson.getAge());
        oldPerson.setName(newPerson.getName());

        Person savedPerson = this.repository.save(oldPerson);

//        Person savedPerson = this.service.updatePersonById(newPerson, id);

        return ResponseEntity.status(HttpStatus.OK).body(savedPerson);
    }

}
