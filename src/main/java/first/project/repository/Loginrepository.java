package first.project.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import first.project.model.Loginmodel;

public interface Loginrepository extends MongoRepository<Loginmodel, String> {
    Loginmodel findByUsernameIgnoreCase(String username);
}