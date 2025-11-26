package com.example.demo.controller;

import com.example.demo.model.Person;
import com.example.demo.service.PersonService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
public class WebController {

    private final PersonService service;

    public WebController(PersonService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String peopleList(Model model) {
        model.addAttribute("people", service.getPeople());
        return "people";
    }

    @GetMapping("/person/{id}")
    public String personView(@PathVariable Long id, Model model) {
        var p = service.getPerson(id);
        if (p.isEmpty()) {
            return "error/404";
        }
        model.addAttribute("person", p.get());
        return "person";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("person", new Person());
        return "form";
    }

    @PostMapping("/add")
    public String addSubmit(@Valid @ModelAttribute("person") Person person,
                            BindingResult result,
                            Model model) {

        if (result.hasErrors()) {
            return "form"; 
        }

        service.addPerson(person);
        return "redirect:/";
    }
}
