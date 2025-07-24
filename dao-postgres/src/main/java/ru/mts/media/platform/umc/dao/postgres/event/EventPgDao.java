package ru.mts.media.platform.umc.dao.postgres.event;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgMapper;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgRepository;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class EventPgDao implements EventSot {

    private final EventPgRepository eventRepository;
    private final EventVenueRepository eventVenueRepository;
    private final VenuePgRepository venuePgRepository;
    private final EventPgMapper eventMapper;
    private final VenuePgMapper venueMapper;

    public void saveEvent(Event event, List<Venue> venues) {
        eventRepository.save(eventMapper.asEntity(event));
        venues.forEach(venue -> eventVenueRepository.save(eventMapper.mapToLink(event, venue)));
    }

    @Override
    public List<Event> getAllEvents() {
        List<EventPgEntity> events = eventRepository.findAll();

        Map<UUID, List<String>> eventIdToVenueRefs = eventVenueRepository.findAll().stream()
                .collect(Collectors.groupingBy(
                        EventVenueLinkEntity::getEventId,
                        Collectors.mapping(EventVenueLinkEntity::getVenueReferenceId, Collectors.toList())
                ));

        Map<String, Venue> venuesByRefId = venuePgRepository.findAll().stream()
                .map(venueMapper::asModel)
                .collect(Collectors.toMap(Venue::getId, Function.identity()));

        return events.stream()
                .map(e -> {
                    Event model = eventMapper.asModel(e);
                    List<Venue> linkedVenues = Optional.ofNullable(eventIdToVenueRefs.get(e.getId()))
                            .orElse(List.of())
                            .stream()
                            .map(venuesByRefId::get)
                            .filter(Objects::nonNull)
                            .toList();

                    model.setVenues(linkedVenues);
                    return model;
                })
                .toList();
    }

    @Override
    public List<Event> getEventsByVenueReferenceId(String venueReferenceId) {

        List<EventVenueLinkEntity> links = eventVenueRepository.findByVenueReferenceId(venueReferenceId);
        if (links.isEmpty()) return List.of();

        Set<UUID> eventIds = links.stream()
                .map(EventVenueLinkEntity::getEventId)
                .collect(Collectors.toSet());

        List<EventPgEntity> events = eventRepository.findAllById(eventIds);

        Venue venue = Optional.ofNullable(venuePgRepository.findByReferenceId(venueReferenceId))
                .map(venueMapper::asModel)
                .orElse(null);
        if (venue == null) return List.of();

        return events.stream()
                .map(eventPgEntity -> {
                    Event event = eventMapper.asModel(eventPgEntity);
                    event.setVenues(List.of(venue));
                    return event;
                })
                .toList();
    }

}
