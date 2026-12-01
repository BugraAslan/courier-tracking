package migros.couriertracking.persistence.mongo.repository;

import migros.couriertracking.persistence.mongo.document.StoreDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StoreRepository extends MongoRepository<StoreDocument, Long> {
}
