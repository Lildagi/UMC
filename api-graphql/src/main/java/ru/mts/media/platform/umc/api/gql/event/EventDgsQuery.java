package ru.mts.media.platform.umc.api.gql.event;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsQuery;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.event.EventDomainService;
import java.util.List;

@DgsComponent
@RequiredArgsConstructor
public class EventDgsQuery {
    private final EventDomainService eventDomainService;

    @DgsQuery
    public List<Event> events() {
        return eventDomainService.getAllEvents();
    }
} 