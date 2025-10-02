package ru.mts.media.platform.umc.domain.event;

import java.util.List;
import java.util.Set;

public interface EventVenueSot {
    List<String> findEventsIdsByVenueRefs(Set<String> venueRefIds);
    List<String> findRefIdsByEventIds(Set<String> eventIds);
}
