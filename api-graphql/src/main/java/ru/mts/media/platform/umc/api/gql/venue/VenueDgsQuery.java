package ru.mts.media.platform.umc.api.gql.venue;

import com.netflix.graphql.dgs.*;
import lombok.RequiredArgsConstructor;
import org.dataloader.DataLoader;
import ru.mts.media.platform.umc.api.gql.event.EventDataLoader;
import ru.mts.media.platform.umc.domain.event.EventVenueSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueSot;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@DgsComponent
@RequiredArgsConstructor
public class VenueDgsQuery {
    private final VenueSot sot;
    private final EventVenueSot eventVenueSot;

    @DgsQuery
    public Venue venueByReferenceId(@InputArgument String id) {
        return Optional.of(id).flatMap(sot::getVenueByReferenceId).orElse(null);
    }

    @DgsQuery
    public List<Venue> findVenues() {
        return sot.findAll();
    }

    @DgsData(parentType = "Venue")
    public CompletableFuture<List<Event>> events(DgsDataFetchingEnvironment dfe) {
        Venue venue = dfe.getSourceOrThrow();
        DataLoader<String, Event> dataLoader = dfe.getDataLoader(EventDataLoader.class);
        List<String> eventIds = eventVenueSot.findEventsIdsByVenueRefs(Set.of(venue.getId()));
        return dataLoader.loadMany(eventIds);
    }
}
