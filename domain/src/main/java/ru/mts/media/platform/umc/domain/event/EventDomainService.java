package ru.mts.media.platform.umc.domain.event;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mts.media.platform.umc.dao.postgres.event.EventPgDao;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.SaveEventInput;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import java.util.List;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgEntity;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgRepository;
import ru.mts.media.platform.umc.dao.postgres.event.EventPgEntity;
import ru.mts.media.platform.umc.dao.postgres.event.EventPgRepository;

import java.util.Set;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventDomainService {
    private final EventPgDao eventPgDao;
    private final VenuePgRepository venuePgRepository;
    private final VenuePgMapper venuePgMapper;
    private final EventPgRepository eventPgRepository;
    private final EventPgMapper eventPgMapper;

    public Event createEvent(SaveEventInput input) {
        EventPgEntity entity = new EventPgEntity();
        entity.setName(input.getName());
        entity.setStartTime(java.time.LocalDateTime.parse(input.getStartTime()));
        entity.setEndTime(java.time.LocalDateTime.parse(input.getEndTime()));
        Set<VenuePgEntity> venues = input.getVenueReferenceIds().stream()
            .map(venuePgRepository::findByReferenceId)
            .flatMap(x -> Optional.ofNullable(x).stream())
            .collect(Collectors.toSet());
        entity.setVenues(venues);
        EventPgEntity saved = eventPgRepository.save(entity);
        return eventPgMapper.toEvent(saved);
    }

    public List<Event> getAllEvents() {
        return eventPgDao.findAll()
                .stream()
                .map(eventPgMapper::toEvent)
                .toList();
    }
} 