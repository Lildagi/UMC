package ru.mts.media.platform.umc.api.gql.venue;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsData;
import com.netflix.graphql.dgs.DgsDataFetchingEnvironment;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.List;

@DgsComponent
@RequiredArgsConstructor
public class VenueEventsDataFetcher {

    private final EventSot eventSot;

    @DgsData(parentType = "Venue", field = "events")
    public List<Event> events(DgsDataFetchingEnvironment dfe) {
        Venue venue = dfe.getSource();
        return eventSot.getEventsByVenueReferenceId(venue.getId());
    }
}
