package first.project.controller;

import first.project.model.Foodmodel;
import first.project.service.Foodservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class Foodcontroller {

    @Autowired
    private Foodservice service;

    @PostMapping
    public Foodmodel placeOrder(@RequestBody Foodmodel order) {
        return service.saveOrder(order);
    }

    @GetMapping
    public List<Foodmodel> getOrders() {
        return service.getAllOrders();
    }
}