package migros.couriertracking.persistence.mongo.document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("Store")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@CompoundIndex(name = "store_unique_index", def = "{'name': 1, 'sportType': 1, 'historyType': 1}", unique = true)
public class StoreDocument {

    @Id
    private String id;
    private String name;
    private double latitude;
    private double longitude;
}
