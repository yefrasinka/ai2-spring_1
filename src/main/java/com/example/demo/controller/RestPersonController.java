package com.example.demo.controller;

import com.example.demo.exception.PersonNotFoundException;
import com.example.demo.model.Person;
import com.example.demo.service.PersonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/people")
public class RestPersonController {

    private final PersonService service;

    public RestPersonController(PersonService service) {
        this.service = service;
    }

    @GetMapping
    public List<Person> getPeople() {
        return service.getPeople();
    }

    @GetMapping("/{id}")
    public Person getPerson(@PathVariable Long id) {
        return service.getPerson(id).orElseThrow(() -> new PersonNotFoundException(id));
    }

    @PostMapping
    public ResponseEntity<Person> addPerson(@Valid @RequestBody Person person) {
        Person created = service.addPerson(person);
        return ResponseEntity.created(URI.create("/api/people/" + created.getId())).body(created);
    }

    @PutMapping("/{id}")
    public Person updatePerson(@PathVariable Long id, @Valid @RequestBody Person person) {
        return service.setPerson(id, person)
                .orElseThrow(() -> new PersonNotFoundException(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable Long id) {
        boolean removed = service.removePerson(id);
        if (!removed) {
            throw new PersonNotFoundException(id);
        }
        return ResponseEntity.noContent().build();
    }
}
