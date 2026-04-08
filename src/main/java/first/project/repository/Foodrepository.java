package first.project.repository;

import first.project.model.Foodmodel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Foodrepository extends MongoRepository<Foodmodel, String> {
}