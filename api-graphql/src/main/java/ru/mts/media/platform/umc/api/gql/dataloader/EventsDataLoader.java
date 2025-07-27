package ru.mts.media.platform.umc.api.gql.dataloader;

import com.netflix.graphql.dgs.DgsDataLoader;
import lombok.RequiredArgsConstructor;
import org.dataloader.BatchLoader;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.stream.Collectors;

/**
 * DataLoader для пакетной загрузки событий по идентификаторам мест проведения.
 */
@DgsDataLoader(name = "events")
@RequiredArgsConstructor
public class EventsDataLoader implements BatchLoader<FullExternalId, List<Event>> {
    private final EventSot eventSot;

    /**
     * Загружает списки событий для каждого идентификатора места проведения.
     *
     * @param keys список идентификаторов мест проведения.
     * @return {@link CompletionStage} со списком списков событий, соответствующим порядку ключей.
     */
    @Override
    public CompletionStage<List<List<Event>>> load(List<FullExternalId> keys) {
        return CompletableFuture.supplyAsync(() -> {
            Map<FullExternalId, List<Event>> eventsByVenue = eventSot.findAllByVenues(keys);
            return keys.stream()
                    .map(key -> eventsByVenue.getOrDefault(key, Collections.emptyList()))
                    .collect(Collectors.toList());
        });
    }
}
