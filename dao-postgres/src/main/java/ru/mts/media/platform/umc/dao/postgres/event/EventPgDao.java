package ru.mts.media.platform.umc.dao.postgres.event;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgDao;
import ru.mts.media.platform.umc.domain.common.exception.EntityNotFoundException;
import ru.mts.media.platform.umc.domain.event.EventCreator;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.CreateEventInput;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * DAO для работы с сущностями Event.
 */
@Component
@RequiredArgsConstructor
public class EventPgDao implements EventSot, EventCreator {
    private final EventPgRepository repository;
    private final EventPgMapper mapper;
    private final VenuePgDao venuePgDao;

    @Override
    @Transactional(readOnly = true)
    public List<Event> findAll() {
        return repository.findAll().stream()
                .map(mapper::asModel)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<Event> findAllByVenue(FullExternalId venueId) {
        return repository.findAllByVenue_BrandAndVenue_ProviderAndVenue_ExternalId(
                        venueId.getBrandId(),
                        venueId.getProviderId(),
                        venueId.getExternalId()
                ).stream()
                .map(mapper::asModel)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Map<FullExternalId, List<Event>> findAllByVenues(List<FullExternalId> venueIds) {
        if (venueIds == null || venueIds.isEmpty()) {
            return Collections.emptyMap();
        }

        Specification<EventPgEntity> spec = (root, query, cb) -> {
            List<Predicate> predicates = venueIds.stream()
                    .map(venueId -> cb.and(
                            cb.equal(root.get("venue").get("brand"), venueId.getBrandId()),
                            cb.equal(root.get("venue").get("provider"), venueId.getProviderId()),
                            cb.equal(root.get("venue").get("externalId"), venueId.getExternalId())
                    ))
                    .collect(Collectors.toList());
            return cb.or(predicates.toArray(new Predicate[0]));
        };

        return repository.findAll(spec).stream()
                .map(mapper::asModel)
                .collect(Collectors.groupingBy(event -> event.getVenue().getExternalId()));
    }

    @Override
    @Transactional
    public Event create(CreateEventInput input) {
        var venueEntity = venuePgDao.findEntityByReferenceId(input.getVenueReferenceId());
        if (venueEntity == null) {
            throw new EntityNotFoundException("Место проведения с referenceId: " + input.getVenueReferenceId() + " не найдено");
        }
        var eventEntity = mapper.toEntity(input, venueEntity);
        var savedEntity = repository.save(eventEntity);
        return mapper.asModel(savedEntity);
    }
}
