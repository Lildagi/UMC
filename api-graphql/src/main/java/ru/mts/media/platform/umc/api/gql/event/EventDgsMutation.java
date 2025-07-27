package ru.mts.media.platform.umc.api.gql.event;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsMutation;
import com.netflix.graphql.dgs.InputArgument;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.event.EventDomainService;
import ru.mts.media.platform.umc.domain.gql.types.CreateEventInput;
import ru.mts.media.platform.umc.domain.gql.types.Event;

/**
 * GraphQL мутации для сущности Event.
 */
@DgsComponent
@RequiredArgsConstructor
public class EventDgsMutation {
    private final EventDomainService domainService;

    /**
     * Мутация для создания нового события.
     *
     * @param input входные данные для создания события.
     * @return созданное событие.
     */
    @DgsMutation
    public Event createEvent(@InputArgument CreateEventInput input) {
        return domainService.create(input);
    }
}
