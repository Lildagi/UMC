package ru.mts.media.platform.umc.api.gql.venue;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsQuery;
import com.netflix.graphql.dgs.InputArgument;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueSot;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@DgsComponent
@RequiredArgsConstructor
public class VenueDgsQuery {
    private final VenueSot sot;

    @DgsQuery
    public Venue venueByReferenceId(@InputArgument String id) {
        return Optional.of(id).flatMap(sot::getVenueByReferenceId).orElse(null);
    }

    @BatchMapping(field = "recentEvents", typeName = "Venue")
    public Map<Venue, List<Event>> recentEvents(List<Venue> venues) {
        Set<String> referenceIds = venues.stream()
                .map(Venue::getId)
                .collect(Collectors.toSet());

        List<Event> recentEvents = sot.findRecentEventsByVenueReferenceIds(referenceIds);

        return venues.stream().collect(Collectors.toMap(
                v -> v,
                v -> recentEvents.stream()
                        .filter(e -> e.getVenues().stream().anyMatch(venue -> venue.getId().equals(v.getId())))
                        .collect(Collectors.toList())
        ));
    }
}
