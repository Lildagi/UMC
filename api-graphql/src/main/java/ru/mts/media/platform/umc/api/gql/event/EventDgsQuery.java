package ru.mts.media.platform.umc.api.gql.event;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsData;
import com.netflix.graphql.dgs.DgsDataFetchingEnvironment;
import com.netflix.graphql.dgs.DgsQuery;
import lombok.RequiredArgsConstructor;
import org.dataloader.DataLoader;
import ru.mts.media.platform.umc.api.gql.venue.VenueDataLoader;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.event.EventVenueSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@DgsComponent
@RequiredArgsConstructor
public class EventDgsQuery {

    private final EventSot eventSot;
    private final EventVenueSot eventVenueSot;

    @DgsQuery
    public List<Event> findEvents() {
        return eventSot.findEvents();
    }

    @DgsData(parentType = "Event")
    public CompletableFuture<List<Venue>> venue(DgsDataFetchingEnvironment dfe) {
        Event event = dfe.getSourceOrThrow();
        DataLoader<String, Venue> dataLoader = dfe.getDataLoader(VenueDataLoader.class);
        List<String> refIds = eventVenueSot.findRefIdsByEventIds(Set.of(event.getId()));
        return dataLoader.loadMany(refIds);
    }
}
