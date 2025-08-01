package ru.mts.media.platform.umc.api.gql.event;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsMutation;
import com.netflix.graphql.dgs.InputArgument;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.event.EventDomainService;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalIdInput;
import ru.mts.media.platform.umc.domain.gql.types.SaveEventInput;

@DgsComponent
@RequiredArgsConstructor
public class EventDgsMutation {
    private final EventDomainService domainService;

    @DgsMutation
    public Event saveEvent(@InputArgument FullExternalIdInput id,
                           @InputArgument SaveEventInput input) {
        var fullExternalId = new FullExternalId();
        fullExternalId.setBrandId(id.getBrandId());
        fullExternalId.setProviderId(id.getProviderId());
        fullExternalId.setExternalId(id.getExternalId());
        
        return domainService.save(fullExternalId, input).getEntity();
    }
} 