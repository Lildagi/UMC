package ru.mts.media.platform.umc.domain.event;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import ru.mts.media.platform.umc.domain.gql.types.CreateEventInput;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueSot;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class EventDomainService {

    private final VenueSot venueSot;
    private final ApplicationEventPublisher eventPublisher;


    public Event create(CreateEventInput input) {
        UUID id = UUID.randomUUID();
        String referenceId = "event-" + id;

        Optional<Venue> venue = venueSot.getVenueByReferenceId(input.getVenueReferenceId());

        Event entity = new Event();
        entity.setId(String.valueOf(id));
        entity.setReferenceId(referenceId);
        entity.setName(input.getName());
        entity.setStartTime(String.valueOf(LocalDateTime.parse(input.getStartTime())));
        entity.setEndTime(String.valueOf(LocalDateTime.parse(input.getEndTime())));
        List<Venue> venues = entity.getVenues();
        if (venue.isPresent() && venues.isEmpty()) {
            venues = new ArrayList<>();
            venues.add(venue.get());
        } else if (venue.isPresent()) {
            venues.add(venue.get());
        }

        eventPublisher.publishEvent(entity);

        return entity;
    }
}
