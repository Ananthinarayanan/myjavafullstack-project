package first.project.service;

import first.project.model.Foodmodel;
import first.project.repository.Foodrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Foodservice {

    @Autowired
    private Foodrepository repository;

    public Foodmodel saveOrder(Foodmodel order) {
        return repository.save(order);
    }

    public List<Foodmodel> getAllOrders() {
        return repository.findAll();
    }
}