package migros.couriertracking.command;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import migros.couriertracking.model.dto.StoreDto;
import migros.couriertracking.persistence.mongo.document.StoreDocument;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

@Component
@RequiredArgsConstructor
public class StoreInitializer implements CommandLineRunner {

    private final MongoTemplate mongoTemplate;
    private final ObjectMapper objectMapper;

    @Override
    @Transactional
    public void run(String @NonNull ... args) throws Exception {
        try (InputStream input = new ClassPathResource("stores.json").getInputStream()) {
            List<StoreDto> stores = objectMapper.readValue(input, new TypeReference<>() {});
            for (StoreDto store : stores) {
                mongoTemplate.upsert(
                        Query.query(Criteria.where("name").is(store.getName())),
                        new Update().set("latitude", store.getLatitude()).set("longitude", store.getLongitude()),
                        StoreDocument.class);
            }
        }
    }
}
