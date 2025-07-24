package ru.mts.media.platform.umc.domain.event;

import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.List;

public interface EventSot {

    void saveEvent(Event event, List<Venue> venues);

    List<Event> getAllEvents();

    List<Event> getEventsByVenueReferenceId(String venueReferenceId);

}
