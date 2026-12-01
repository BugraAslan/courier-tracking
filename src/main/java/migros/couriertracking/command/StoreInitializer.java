package nakitera.assetservice.command;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import nakitera.assetservice.persistence.entity.AssetEntity;
import nakitera.assetservice.persistence.repository.AssetRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CustomerAssetInitializer implements CommandLineRunner {

    private final AssetRepository assetRepository;

    @Override
    @Transactional
    public void run(String @NonNull ... args) {
        for (long customerId = 1; customerId <= 5; customerId++) {
            Optional<AssetEntity> optionalAsset = assetRepository.findByCustomerIdAndName(customerId, "TRY");
            if (optionalAsset.isEmpty()) {
                AssetEntity asset = new AssetEntity();
                asset.setCustomerId(customerId);
                asset.setName("TRY");
                asset.setSize(BigDecimal.valueOf(customerId * 100));
                asset.setUsableSize(BigDecimal.valueOf(customerId * 100));
                assetRepository.save(asset);
            }
        }
    }
}
