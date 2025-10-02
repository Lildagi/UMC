package ru.mts.media.platform.umc.api.gql.venue;

import com.netflix.graphql.dgs.DgsDataLoader;
import lombok.RequiredArgsConstructor;
import org.dataloader.MappedBatchLoader;
import org.jetbrains.annotations.NotNull;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueDomainService;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

@DgsDataLoader
@RequiredArgsConstructor
public class VenueDataLoader implements MappedBatchLoader<String, Venue> {

    private final VenueDomainService venueDomainService;

    @NotNull
    @Override
    public CompletionStage<Map<String, Venue>> load(@NotNull Set<String> refIds) {
        return CompletableFuture.completedFuture(venueDomainService.getVenuesByRefIds(refIds));
    }
}
