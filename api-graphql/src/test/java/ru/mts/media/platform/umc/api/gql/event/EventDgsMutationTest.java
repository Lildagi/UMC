package ru.mts.media.platform.umc.api.gql.event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mts.media.platform.umc.domain.event.EventDomainService;
import ru.mts.media.platform.umc.domain.event.EventSave;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalIdInput;
import ru.mts.media.platform.umc.domain.gql.types.SaveEventInput;

import java.time.OffsetDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventDgsMutationTest {

    @Mock
    private EventDomainService domainService;

    @Mock
    private Event event;

    @Mock
    private EventSave eventSave;

    private EventDgsMutation eventDgsMutation;

    @BeforeEach
    void setUp() {
        eventDgsMutation = new EventDgsMutation(domainService);
    }

    @Test
    void saveEvent_ShouldSaveAndReturnEvent() {
        var id = new FullExternalIdInput();
        id.setBrandId("brand1");
        id.setProviderId("provider1");
        id.setExternalId("ext1");

        var input = new SaveEventInput();
        input.setName("Test Event");
        input.setStartTime(OffsetDateTime.now());
        input.setEndTime(OffsetDateTime.now().plusHours(2));
        input.setVenueReferenceIds(List.of("venue1", "venue2"));

        when(domainService.save(any(FullExternalId.class), eq(input))).thenReturn(eventSave);
        when(eventSave.getEntity()).thenReturn(event);

        var result = eventDgsMutation.saveEvent(id, input);

        assertThat(result).isEqualTo(event);
        verify(domainService).save(any(FullExternalId.class), eq(input));
        verify(eventSave).getEntity();
    }

    @Test
    void saveEvent_ShouldConvertFullExternalIdInputToFullExternalId() {
        var id = new FullExternalIdInput();
        id.setBrandId("brand1");
        id.setProviderId("provider1");
        id.setExternalId("ext1");

        var input = new SaveEventInput();
        input.setName("Test Event");
        input.setStartTime(OffsetDateTime.now());
        input.setEndTime(OffsetDateTime.now().plusHours(2));
        input.setVenueReferenceIds(List.of("venue1"));

        when(domainService.save(any(FullExternalId.class), eq(input))).thenReturn(eventSave);
        when(eventSave.getEntity()).thenReturn(event);

        eventDgsMutation.saveEvent(id, input);

        verify(domainService).save(argThat(fullExternalId -> 
            fullExternalId.getBrandId().equals("brand1") &&
            fullExternalId.getProviderId().equals("provider1") &&
            fullExternalId.getExternalId().equals("ext1")
        ), eq(input));
    }
} 