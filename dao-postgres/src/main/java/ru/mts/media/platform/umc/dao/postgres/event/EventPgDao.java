package ru.mts.media.platform.umc.dao.postgres.event;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import ru.mts.media.platform.umc.domain.event.EventSave;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;

import java.util.*;

@Component
@RequiredArgsConstructor
class EventPgDao implements EventSot {

    private final EventPgRepository repository;

    private final EventVenuePgRepository eventVenuePgRepository;

    private final EventPgMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<Event> getEventById(String id) {
        return Optional.ofNullable(mapper.asModel(repository.findById(id).orElse(null)));
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Event> getEventsByIds(Set<String> ids) {
        Map<String, Event> result = new HashMap<>();
        for (String id : ids) {
            var event = getEventById(id);
            event.ifPresent(value -> result.put(id, value));
        }

        return result;
    }

    @EventListener
    public void handleEventCreatedEvent(EventSave evt) {
        Optional<EventPgEntity> eventPgEntity = evt.unwrap()
                .map(mapper::asEntity);
        eventPgEntity
                .ifPresent(repository::save);
        List<EventVenueEntity> eventVenueEntities = new ArrayList<>();
        eventPgEntity
                .map(EventPgEntity::getVenueReferenceIds)
                .ifPresent(refId -> refId.forEach(id -> eventVenueEntities.add(mapper.asEventVenueEntity(eventPgEntity.get(), id))));
        if (!CollectionUtils.isEmpty(eventVenueEntities)) {
            eventVenuePgRepository.saveAll(eventVenueEntities);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Event> findEvents() {
        return repository.findAll().stream().map(mapper::asModel).toList();
    }
}
