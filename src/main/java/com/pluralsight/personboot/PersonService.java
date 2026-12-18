package com.pluralsight.personboot;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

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

    public Person createPerson(Person person) {
        return this.repository.save(person);
    }

    public void deletePersonById(Long id) {
        Person person = this.repository.findById(id).orElse(null);

        if(person == null) {
            throw new EntityNotFoundException();
        }

        this.repository.deleteById(id);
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

    public List<Person> getPeopleByMinimumAge(int age) {
        return this.repository.findByAgeGreaterThanEqual(age);
    }

    public boolean existsByName(String name) {
        return this.repository.existsByName(name);
    }

//    public

}
