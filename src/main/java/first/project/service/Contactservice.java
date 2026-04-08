package first.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import first.project.model.Contactmodel;
import first.project.repository.Contactrepository;

@Service
public class Contactservice {

    @Autowired
    private Contactrepository repository;

    public Contactmodel saveMessage(Contactmodel contact) {
        return repository.save(contact);
    }
}