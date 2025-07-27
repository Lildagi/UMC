package ru.mts.media.platform.umc.api.gql.event;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsQuery;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;

import java.util.List;

/**
 * GraphQL запросы для сущности Event.
 */
@DgsComponent
@RequiredArgsConstructor
public class EventDgsQuery {
    private final EventSot sot;

    /**
     * Запрос для получения всех событий.
     *
     * @return список всех событий.
     */
    @DgsQuery
    public List<Event> events() {
        return sot.findAll();
    }
}
