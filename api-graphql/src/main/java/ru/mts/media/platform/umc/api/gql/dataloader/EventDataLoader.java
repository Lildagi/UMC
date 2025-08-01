package ru.mts.media.platform.umc.api.gql.dataloader;

import com.netflix.graphql.dgs.DgsDataLoader;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@DgsDataLoader(name = "events")
@RequiredArgsConstructor
public class EventDataLoader {

    private final EventSot eventSot;

    public CompletableFuture<Map<String, Event>> load(Set<String> keys) {
        return CompletableFuture.supplyAsync(() ->
            eventSot.getAllEvents().stream()
                    .filter(event -> keys.contains(event.getId()))
                    .collect(Collectors.toMap(
                            Event::getId,
                            event -> event
                    ))
        );
    }
}
