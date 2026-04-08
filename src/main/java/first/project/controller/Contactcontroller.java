package first.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import first.project.model.Contactmodel;
import first.project.service.Contactservice;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class Contactcontroller {

    @Autowired
    private Contactservice service;

    @PostMapping("/contact")
    public Contactmodel saveContact(@RequestBody Contactmodel contact) {
        return service.saveMessage(contact);
    }
}