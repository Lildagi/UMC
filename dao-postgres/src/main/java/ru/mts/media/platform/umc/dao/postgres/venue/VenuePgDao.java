package ru.mts.media.platform.umc.dao.postgres.venue;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mts.media.platform.umc.dao.postgres.common.FullExternalIdPk;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class VenuePgDao {
    private final VenuePgRepository repository;

    public Optional<VenuePgEntity> getVenueByReferenceId(String id) {
        return Optional.ofNullable(repository.findByReferenceId(id));
    }

    public Optional<VenuePgEntity> getVenueById(String brand, String provider, String externalId) {
        return repository.findById(new FullExternalIdPk(brand, provider, externalId));
    }
}
