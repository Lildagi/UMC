package ru.mts.media.platform.umc.domain.event;

import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;

import java.util.List;
import java.util.Map;

public interface EventSot {
    List<Event> findAll();

    List<Event> findAllByVenue(FullExternalId venueId);

    Map<FullExternalId, List<Event>> findAllByVenues(List<FullExternalId> venueIds);
}
