package ru.mts.media.platform.umc.domain.event;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.SaveEventInput;
import ru.mts.media.platform.umc.domain.venue.VenueSot;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class EventDomainService {
    private final ApplicationEventPublisher eventPublisher;
    private final EventDomainServiceMapper mapper;
    private final EventSot eventSot;
    private final VenueSot venueSot;

    public EventSave save(SaveEventInput input) {
        Event event = mapper.fromInput(input);
        venueSot.getVenueByReferenceId(input.getVenueReferenceId()).ifPresent(venue -> event.setVenue(List.of(venue)));
        var evt = Optional.of(event)
                .map(applyPatch(input))
                .map(EventSave::new)
                .orElse(null);

        eventPublisher.publishEvent(evt);

        return evt;
    }

    private Function<Event, Event> applyPatch(SaveEventInput updates) {
        return x -> mapper.patch(x, updates);
    }

    public Map<String, Event> getEventsByIds(Set<String> ids) {
        return eventSot.getEventsByIds(ids);
    }
}
