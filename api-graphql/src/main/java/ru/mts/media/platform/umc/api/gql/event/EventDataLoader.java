package ru.mts.media.platform.umc.api.gql.event;

import com.netflix.graphql.dgs.DgsDataLoader;
import lombok.RequiredArgsConstructor;
import org.dataloader.MappedBatchLoader;
import org.jetbrains.annotations.NotNull;
import ru.mts.media.platform.umc.domain.event.EventDomainService;
import ru.mts.media.platform.umc.domain.gql.types.Event;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

@DgsDataLoader
@RequiredArgsConstructor
public class EventDataLoader implements MappedBatchLoader<String, Event> {

    private final EventDomainService eventDomainService;

    @NotNull
    @Override
    public CompletionStage<Map<String, Event>> load(@NotNull Set<String> ids) {
        return CompletableFuture.completedFuture(eventDomainService.getEventsByIds(ids));
    }
}
