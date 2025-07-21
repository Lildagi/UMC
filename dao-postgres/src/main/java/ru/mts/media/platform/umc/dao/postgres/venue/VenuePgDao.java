package ru.mts.media.platform.umc.dao.postgres.venue;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import ru.mts.media.platform.umc.dao.postgres.event.EventPgEntity;
import ru.mts.media.platform.umc.dao.postgres.event.EventPgMapper;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueSave;
import ru.mts.media.platform.umc.domain.venue.VenueSot;

import java.util.*;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
class VenuePgDao implements VenueSot {
    private final VenuePgRepository repository;
    private final VenuePgMapper mapper;
    private final EventPgMapper eventPgMapper;

    public Optional<Venue> getVenueByReferenceId(String id) {
        return Optional.of(id)
                .map(repository::findByReferenceId)
                .map(mapper::asModel);
    }

    @Override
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
    public List<Event> findRecentEventsByVenueReferenceIds(Collection<String> referenceIds) {
        List<VenuePgEntity> venues = repository.findAllByReferenceIdIn(referenceIds);

        Set<EventPgEntity> events = new HashSet<>();
        for (VenuePgEntity venue : venues) {
            events.addAll(venue.getEvents());
        }

        return events.stream()
                .sorted(Comparator.comparing(EventPgEntity::getStartTime).reversed())
                .map(eventPgMapper::toDomain)
                .collect(Collectors.toList());
    }
}
