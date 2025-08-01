package ru.mts.media.platform.umc.api.gql.dataloader;

import com.netflix.graphql.dgs.DgsDataLoader;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@DgsDataLoader(name = "eventVenues")
@RequiredArgsConstructor
public class EventVenuesDataLoader {
    
    private final EventSot eventSot;
    
    public CompletableFuture<Map<String, List<Venue>>> load(Set<String> eventIds) {
        return CompletableFuture.supplyAsync(() -> 
            eventSot.getAllEvents().stream()
                    .filter(event -> eventIds.contains(event.getId()))
                    .collect(Collectors.toMap(
                            Event::getId,
                            Event::getVenues
                    ))
        );
    }
} 