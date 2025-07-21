package ru.mts.media.platform.umc.api.gql.event;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsMutation;
import com.netflix.graphql.dgs.InputArgument;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.event.EventDomainService;
import ru.mts.media.platform.umc.domain.gql.types.CreateEventInput;
import ru.mts.media.platform.umc.domain.gql.types.Event;

@DgsComponent
@RequiredArgsConstructor
public class EventMutation {

    private final EventDomainService eventDomainService;

    @DgsMutation
    public Event createEvent(@InputArgument("input") CreateEventInput input) {
        return eventDomainService.create(input);
    }
}