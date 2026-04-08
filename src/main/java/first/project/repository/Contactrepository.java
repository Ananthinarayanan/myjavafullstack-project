package first.project.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import first.project.model.Contactmodel;

public interface Contactrepository extends MongoRepository<Contactmodel, String> {

}