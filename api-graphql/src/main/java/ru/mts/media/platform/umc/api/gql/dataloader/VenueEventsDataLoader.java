package ru.mts.media.platform.umc.api.gql.dataloader;

import com.netflix.graphql.dgs.DgsDataLoader;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.venue.VenueSot;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.gql.types.Event;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@DgsDataLoader(name = "venueEvents")
@RequiredArgsConstructor
public class VenueEventsDataLoader {
    
    private final VenueSot venueSot;
    
    public CompletableFuture<Map<String, List<Event>>> load(Set<String> venueIds) {
        return CompletableFuture.supplyAsync(() -> 
            venueSot.getAllVenues().stream()
                    .filter(venue -> venueIds.contains(venue.getId()))
                    .collect(Collectors.toMap(
                            Venue::getId,
                            Venue::getEvents
                    ))
        );
    }
} 