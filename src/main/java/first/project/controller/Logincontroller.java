package first.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import first.project.model.Loginmodel;
import first.project.service.Loginservice;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class Logincontroller {

    @Autowired
    private Loginservice service;

    @PostMapping("/login")
    public String login(@RequestBody Loginmodel user) {
        return service.login(user);
    }

    @PostMapping("/register")
    public Loginmodel register(@RequestBody Loginmodel user) {
        return service.register(user);
    }
}