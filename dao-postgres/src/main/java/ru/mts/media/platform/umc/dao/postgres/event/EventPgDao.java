package ru.mts.media.platform.umc.dao.postgres.event;

import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import ru.mts.media.platform.umc.domain.event.EventSave;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;

@Component
@RequiredArgsConstructor
class EventPgDao implements EventSot {
    private final EventPgRepository repository;
    private final EventPgMapper mapper;

    @Override
    public Optional<Event> getEventByReferenceId(String id) {
        return repository.findByReferenceIdWithVenues(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Event> getEventById(FullExternalId externalId) {
        return Optional.of(externalId)
                .map(mapper::toEntityId)
                .flatMap(repository::findById)
                .map(mapper::toDomain);
    }

    @Override
    public List<Event> getAllEvents() {
        return repository.findAllWithVenues().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @EventListener
    public void handleEventCreatedEvent(EventSave evt) {
        evt.unwrap()
                .map(mapper::asEntity)
                .ifPresent(repository::save);
    }
}
