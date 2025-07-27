package ru.mts.media.platform.umc.api.gql.venue;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsData;
import com.netflix.graphql.dgs.DgsDataFetchingEnvironment;
import org.dataloader.DataLoader;
import ru.mts.media.platform.umc.api.gql.dataloader.EventsDataLoader;
import ru.mts.media.platform.umc.domain.gql.DgsConstants;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Data fetcher для поля {@code events} в типе {@link Venue}.
 */
@DgsComponent
public class VenueDataFetcher {

    /**
     * Загружает события для места проведения, используя {@link DataLoader}
     * для решения проблемы N+1.
     *
     * @param dfe среда выполнения запроса.
     * @return {@link CompletableFuture} со списком событий.
     */
    @DgsData(parentType = DgsConstants.VENUE.TYPE_NAME, field = DgsConstants.VENUE.Events)
    public CompletableFuture<List<Event>> events(DgsDataFetchingEnvironment dfe) {
        DataLoader<FullExternalId, List<Event>> eventsDataLoader = dfe.getDataLoader(EventsDataLoader.class);
        Venue venue = dfe.getSource();
        return eventsDataLoader.load(venue.getExternalId());
    }
}
