package com.example.demo.service;

import com.example.demo.model.Person;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PersonService {

    private final List<Person> people = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @PostConstruct
    public void init() {
        Person p1 = new Person();
        p1.setId(idGenerator.getAndIncrement());
        p1.setFirstName("Anna");
        p1.setFamilyName("Nowak");

        Person p2 = new Person();
        p2.setId(idGenerator.getAndIncrement());
        p2.setFirstName("Jan");
        p2.setFamilyName("Kowalski");

        people.add(p1);
        people.add(p2);
    }

    public List<Person> getPeople() {
        return people;
    }

    public Optional<Person> getPerson(Long id) {
        return people.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Person addPerson(Person person) {
        person.setId(idGenerator.getAndIncrement());
        people.add(person);
        return person;
    }

    public Optional<Person> setPerson(Long id, Person updated) {
        return getPerson(id).map(existing -> {
            existing.setFirstName(updated.getFirstName());
            existing.setFamilyName(updated.getFamilyName());
            return existing;
        });
    }

    public boolean removePerson(Long id) {
        return people.removeIf(p -> p.getId().equals(id));
    }
}
