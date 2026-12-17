package com.pluralsight.personboot;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class PersonService {

    PersonRepository repository;

    @Autowired
    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    public List<Person> getAllPeople() {
        return this.repository.findAll();
    }

    public Person getPersonById(Long id) {
        return this.repository.findById(id).orElse(null);
    }

    public Person updatePersonById(Person newPerson, Long id) {
        Person oldPerson = this.repository.findById(id).orElse(null);
        if(oldPerson == null) {
            throw new EntityNotFoundException();
        }

        oldPerson.setAge(newPerson.getAge());
        oldPerson.setName(newPerson.getName());

        return this.repository.save(oldPerson);
    }

//    public

}
