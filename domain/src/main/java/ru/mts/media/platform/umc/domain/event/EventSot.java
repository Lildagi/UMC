package ru.mts.media.platform.umc.domain.event;

import ru.mts.media.platform.umc.domain.gql.types.Event;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public interface EventSot {
    List<Event> findEvents();

    Optional<Event> getEventById(String id);

    Map<String, Event> getEventsByIds(Set<String> ids);
}
