package com.docker.docerlab;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Optional;

@RestController
public class HelloController {

    @Autowired
    private PersonRepository personRepository;

    @GetMapping("/api/hello")
    public String sayHello() {
        Optional<Person> firstPerson = personRepository.findById(1L);

        if (firstPerson.isPresent()) {

            return "Hello, " + firstPerson.get().getName() + "!";
        } else {

            return "Hello, World!";
        }
    }
}