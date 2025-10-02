package ru.mts.media.platform.umc.dao.postgres.event;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.mts.media.platform.umc.domain.event.EventVenueSot;

import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
class EventVenuePgDao implements EventVenueSot {

    private final EventVenuePgRepository eventVenuePgRepository;

    @Override
    @Transactional(readOnly = true)
    public List<String> findEventsIdsByVenueRefs(Set<String> venueRefIds) {
        return eventVenuePgRepository.findAllEventIdsByRefIds(venueRefIds);
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> findRefIdsByEventIds(Set<String> eventIds) {
        return eventVenuePgRepository.findAllRefIdsByEventIds(eventIds);
    }
}
