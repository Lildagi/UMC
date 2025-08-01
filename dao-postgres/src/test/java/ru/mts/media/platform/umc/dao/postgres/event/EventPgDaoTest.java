package ru.mts.media.platform.umc.dao.postgres.event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mts.media.platform.umc.domain.event.EventSave;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventPgDaoTest {

    @Mock
    private EventPgRepository repository;

    @Mock
    private EventPgMapper mapper;

    @Mock
    private EventPgEntity eventEntity;

    @Mock
    private Event event;

    @Mock
    private FullExternalId externalId;

    private EventPgDao eventPgDao;

    @BeforeEach
    void setUp() {
        eventPgDao = new EventPgDao(repository, mapper);
    }

    @Test
    void getEventByReferenceId_WhenEventExists_ShouldReturnEvent() {
        var referenceId = "event-ref-1";
        when(repository.findByReferenceIdWithVenues(referenceId)).thenReturn(Optional.of(eventEntity));
        when(mapper.toDomain(eventEntity)).thenReturn(event);

        var result = eventPgDao.getEventByReferenceId(referenceId);

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(event);
        verify(repository).findByReferenceIdWithVenues(referenceId);
        verify(mapper).toDomain(eventEntity);
    }

    @Test
    void getEventByReferenceId_WhenEventDoesNotExist_ShouldReturnEmpty() {
        var referenceId = "non-existent-event";
        when(repository.findByReferenceIdWithVenues(referenceId)).thenReturn(Optional.empty());

        var result = eventPgDao.getEventByReferenceId(referenceId);

        assertThat(result).isEmpty();
        verify(repository).findByReferenceIdWithVenues(referenceId);
        verify(mapper, never()).toDomain(any());
    }

    @Test
    void getEventById_WhenEventExists_ShouldReturnEvent() {
        var pk = new ru.mts.media.platform.umc.dao.postgres.common.FullExternalIdPk();
        pk.setBrand("brand1");
        pk.setProvider("provider1");
        pk.setExternalId("ext1");

        when(mapper.toEntityId(externalId)).thenReturn(pk);
        when(repository.findById(pk)).thenReturn(Optional.of(eventEntity));
        when(mapper.toDomain(eventEntity)).thenReturn(event);

        var result = eventPgDao.getEventById(externalId);

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(event);
        verify(mapper).toEntityId(externalId);
        verify(repository).findById(pk);
        verify(mapper).toDomain(eventEntity);
    }

    @Test
    void getEventById_WhenEventDoesNotExist_ShouldReturnEmpty() {
        var pk = new ru.mts.media.platform.umc.dao.postgres.common.FullExternalIdPk();
        pk.setBrand("brand1");
        pk.setProvider("provider1");
        pk.setExternalId("ext1");

        when(mapper.toEntityId(externalId)).thenReturn(pk);
        when(repository.findById(pk)).thenReturn(Optional.empty());

        var result = eventPgDao.getEventById(externalId);

        assertThat(result).isEmpty();
        verify(mapper).toEntityId(externalId);
        verify(repository).findById(pk);
        verify(mapper, never()).toDomain(any());
    }

    @Test
    void getAllEvents_ShouldReturnAllEvents() {
        var eventEntity1 = mock(EventPgEntity.class);
        var eventEntity2 = mock(EventPgEntity.class);
        var event1 = mock(Event.class);
        var event2 = mock(Event.class);

        when(repository.findAllWithVenues()).thenReturn(List.of(eventEntity1, eventEntity2));
        when(mapper.toDomain(eventEntity1)).thenReturn(event1);
        when(mapper.toDomain(eventEntity2)).thenReturn(event2);

        var result = eventPgDao.getAllEvents();

        assertThat(result).hasSize(2);
        assertThat(result).containsExactly(event1, event2);
        verify(repository).findAllWithVenues();
        verify(mapper).toDomain(eventEntity1);
        verify(mapper).toDomain(eventEntity2);
    }

    @Test
    void handleEventCreatedEvent_WhenEventExists_ShouldSaveEvent() {
        var eventSave = new EventSave(event);
        when(mapper.asEntity(event)).thenReturn(eventEntity);

        eventPgDao.handleEventCreatedEvent(eventSave);

        verify(mapper).asEntity(event);
        verify(repository).save(eventEntity);
    }

    @Test
    void handleEventCreatedEvent_WhenEventIsNull_ShouldNotSave() {
        var eventSave = new EventSave(null);

        eventPgDao.handleEventCreatedEvent(eventSave);

        verify(mapper, never()).asEntity(any());
        verify(repository, never()).save(any());
    }
} 