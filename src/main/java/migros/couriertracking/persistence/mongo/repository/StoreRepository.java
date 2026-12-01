package migros.couriertracking.persistence.mongo.repository;

import migros.couriertracking.persistence.mongo.document.CourierDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CourierRepository extends MongoRepository<CourierDocument, Long> {
}
