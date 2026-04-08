package first.project.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import first.project.model.Bookingmodel;

public interface Bookingrepository extends MongoRepository<Bookingmodel, String> {

}