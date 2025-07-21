package ru.mts.media.platform.umc.api.gql.event;

import com.netflix.graphql.dgs.DgsComponent;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@DgsComponent
@RequiredArgsConstructor
public class EventDgsQuery {

    private final EventSot eventSot;

    @BatchMapping(typeName = "Event", field = "venues")
    public Map<Event, List<Venue>> getEventWithValues(List<Event> events) {
        Set<UUID> eventIds = events.stream()
                .map(Event::getId)
                .map(UUID::fromString)
                .collect(Collectors.toSet());

        List<Event> fetched = eventSot.findAllByIdWithVenues(eventIds);

        Map<UUID, List<Venue>> venuesByEventId = fetched.stream()
                .collect(Collectors.toMap(
                        e -> UUID.fromString(e.getId()),
                        Event::getVenues
                ));

        return events.stream()
                .collect(Collectors.toMap(
                        e -> e,
                        e -> venuesByEventId.getOrDefault(UUID.fromString(e.getId()), List.of())
                ));
    }
}
