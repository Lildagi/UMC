package ru.mts.media.platform.umc.domain.event;

import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.Event;

import java.util.List;
import java.util.Optional;

public interface EventSot {
    Optional<Event> getEventByReferenceId(String id);

    Optional<Event> getEventById(FullExternalId externalId);
    
    List<Event> getAllEvents();
} 