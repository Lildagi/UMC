package ru.mts.media.platform.umc.dao.postgres.venue;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueSave;
import ru.mts.media.platform.umc.domain.venue.VenueSot;

import java.util.*;

@Component
@RequiredArgsConstructor
class VenuePgDao implements VenueSot {
    private final VenuePgRepository repository;
    private final VenuePgMapper mapper;

    @Transactional(readOnly = true)
    public Optional<Venue> getVenueByReferenceId(String id) {
        return Optional.of(id)
                .map(repository::findByReferenceId)
                .map(mapper::asModel);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Venue> getVenueById(FullExternalId externalId) {
        Optional.of(externalId)
                .map(mapper::asPk)
                .flatMap(repository::findById);
        return Optional.empty();
    }

    @EventListener
    public void handleVenueCreatedEvent(VenueSave evt) {
        evt.unwrap()
                .map(mapper::asEntity)
                .ifPresent(repository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Venue> getVenuesByRefIds(Set<String> referenceIds) {
        Map<String, Venue> result = new HashMap<>();
        for (String refId : referenceIds) {
            var venue = getVenueByReferenceId(refId);
            venue.ifPresent(value -> result.put(refId, value));
        }

        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Venue> findAll() {
        return repository.findAll().stream().map(mapper::asModel).toList();
    }
}
