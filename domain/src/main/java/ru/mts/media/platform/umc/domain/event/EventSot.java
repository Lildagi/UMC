package ru.mts.media.platform.umc.domain.event;


import ru.mts.media.platform.umc.domain.gql.types.Event;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface EventSot {
    List<Event> findAllByIdWithVenues(Collection<UUID> ids);
}
