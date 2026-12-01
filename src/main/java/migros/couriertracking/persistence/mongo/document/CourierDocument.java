package migros.couriertracking.persistence.mongo.document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document("StoreEntrance")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@CompoundIndex(name = "store_entrance_unique_index", def = "{'courierId': 1, 'storeId': 1, 'entranceDate': 1}", unique = true)
public class StoreEntranceDocument {

    @Id
    private String id;
    private Long courierId;
    private Long storeId;
    private LocalDateTime entranceDate;
}
