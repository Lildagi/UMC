package ru.mts.media.platform.umc.dao.postgres.event;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.domain.Specification;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgDao;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgEntity;
import ru.mts.media.platform.umc.domain.common.exception.EntityNotFoundException;
import ru.mts.media.platform.umc.domain.gql.types.CreateEventInput;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventPgDaoTest {

    @Mock
    private EventPgRepository repository;
    @Mock
    private EventPgMapper mapper;
    @Mock
    private VenuePgDao venuePgDao;

    @InjectMocks
    private EventPgDao eventPgDao;

    @Test
    void shouldFindAllEvents() {
        // given
        var entity = new EventPgEntity();
        var model = new Event();
        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.asModel(entity)).thenReturn(model);

        // when
        var result = eventPgDao.findAll();

        // then
        assertEquals(List.of(model), result);
    }

    @Test
    void shouldFindAllByVenue() {
        // given
        var venueId = new FullExternalId("p1", "b1", "e1");
        var entity = new EventPgEntity();
        var model = new Event();
        when(repository.findAllByVenue_BrandAndVenue_ProviderAndVenue_ExternalId("b1", "p1", "e1"))
                .thenReturn(List.of(entity));
        when(mapper.asModel(entity)).thenReturn(model);

        // when
        var result = eventPgDao.findAllByVenue(venueId);

        // then
        assertEquals(List.of(model), result);
    }

    @Test
    @SuppressWarnings("unchecked")
    void shouldFindAllByVenues() {
        // given
        var venueId = new FullExternalId("p1", "b1", "e1");
        var venue = new Venue();
        venue.setExternalId(venueId);
        var entity = new EventPgEntity();
        var model = new Event();
        model.setVenue(venue);
        when(repository.findAll(any(Specification.class))).thenReturn(List.of(entity));
        when(mapper.asModel(entity)).thenReturn(model);

        // when
        Map<FullExternalId, List<Event>> result = eventPgDao.findAllByVenues(List.of(venueId));

        // then
        assertTrue(result.containsKey(venueId));
        assertEquals(List.of(model), result.get(venueId));
    }

    @Test
    void shouldCreateEvent() {
        // given
        var input = new CreateEventInput();
        input.setVenueReferenceId("ref-1");
        var venueEntity = new VenuePgEntity();
        var eventEntity = new EventPgEntity();
        var savedEventEntity = new EventPgEntity();
        var model = new Event();

        when(venuePgDao.findEntityByReferenceId("ref-1")).thenReturn(venueEntity);
        when(mapper.toEntity(input, venueEntity)).thenReturn(eventEntity);
        when(repository.save(eventEntity)).thenReturn(savedEventEntity);
        when(mapper.asModel(savedEventEntity)).thenReturn(model);

        // when
        var result = eventPgDao.create(input);

        // then
        assertEquals(model, result);
        verify(repository).save(eventEntity);
    }

    @Test
    void shouldThrowWhenCreateEventAndVenueNotFound() {
        // given
        var input = new CreateEventInput();
        input.setVenueReferenceId("ref-1");
        when(venuePgDao.findEntityByReferenceId("ref-1")).thenReturn(null);

        // when/then
        assertThrows(EntityNotFoundException.class, () -> eventPgDao.create(input));
    }
}
