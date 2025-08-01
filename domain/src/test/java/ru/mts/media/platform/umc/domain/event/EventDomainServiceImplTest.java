package ru.mts.media.platform.umc.domain.event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.SaveEventInput;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventDomainServiceImplTest {

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @Mock
    private EventSot eventSot;

    @Mock
    private EventDomainServiceMapper eventMapper;

    private EventDomainServiceImpl eventDomainService;

    @BeforeEach
    void setUp() {
        eventDomainService = new EventDomainServiceImpl(eventPublisher, eventSot, eventMapper);
    }

    @Test
    void save_WhenEventExists_ShouldUpdateAndPublishEvent() {
        var externalId = new FullExternalId();
        externalId.setBrandId("brand1");
        externalId.setProviderId("provider1");
        externalId.setExternalId("ext1");

        var input = new SaveEventInput();
        input.setName("Updated Event");
        input.setStartTime(OffsetDateTime.now());
        input.setEndTime(OffsetDateTime.now().plusHours(2));
        input.setVenueReferenceIds(List.of("venue1", "venue2"));

        var existingEvent = new Event();
        existingEvent.setId("event1");
        existingEvent.setName("Old Event");

        var updatedEvent = new Event();
        updatedEvent.setId("event1");
        updatedEvent.setName("Updated Event");

        when(eventSot.getEventById(externalId)).thenReturn(Optional.of(existingEvent));
        when(eventMapper.patch(existingEvent, input)).thenReturn(updatedEvent);

        var result = eventDomainService.save(externalId, input);

        assertThat(result).isNotNull();
        assertThat(result.getEntity()).isEqualTo(updatedEvent);
        verify(eventPublisher).publishEvent(any(EventSave.class));
        verify(eventSot).getEventById(externalId);
        verify(eventMapper).patch(existingEvent, input);
    }

    @Test
    void save_WhenEventDoesNotExist_ShouldReturnNull() {
        var externalId = new FullExternalId();
        externalId.setBrandId("brand1");
        externalId.setProviderId("provider1");
        externalId.setExternalId("ext1");

        var input = new SaveEventInput();
        input.setName("New Event");
        input.setStartTime(OffsetDateTime.now());
        input.setEndTime(OffsetDateTime.now().plusHours(2));
        input.setVenueReferenceIds(List.of("venue1"));

        when(eventSot.getEventById(externalId)).thenReturn(Optional.empty());

        var result = eventDomainService.save(externalId, input);

        assertThat(result).isNull();
        verify(eventSot).getEventById(externalId);
        verify(eventMapper, never()).patch(any(), any());
    }
} 