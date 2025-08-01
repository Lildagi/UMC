package ru.mts.media.platform.umc.api.gql.dataloader;

import com.netflix.graphql.dgs.DgsDataLoader;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.venue.VenueSot;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@DgsDataLoader(name = "venues")
@RequiredArgsConstructor
public class VenueDataLoader {

    private final VenueSot venueSot;

    public CompletableFuture<Map<String, Venue>> load(Set<String> keys) {
        return CompletableFuture.supplyAsync(() ->
            venueSot.getAllVenues().stream()
                    .filter(venue -> keys.contains(venue.getId()))
                    .collect(Collectors.toMap(
                            Venue::getId,
                            venue -> venue
                    ))
        );
    }
}
