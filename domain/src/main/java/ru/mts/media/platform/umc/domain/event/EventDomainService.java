package ru.mts.media.platform.umc.domain.event;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.SaveEventInput;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueSot;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EventDomainService {

    private final EventSot eventSot;
    private final VenueSot venueSot;
    private final EventDomainServiceMapper mapper;
    private final ApplicationEventPublisher eventPublisher;

    public EventSave save(SaveEventInput input) {
        Event event = mapper.fromInput(input);

        List<Venue> venues = input.getVenueReferenceIds().stream()
                .map(venueSot::getVenueByReferenceId)
                .flatMap(Optional::stream)
                .toList();

        eventSot.saveEvent(event, venues);
        event.setVenues(venues);

        var evt = new EventSave(event);
        eventPublisher.publishEvent(evt);

        return evt;
    }
}


