package ru.mts.media.platform.umc.api.gql.event;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;

@ExtendWith(MockitoExtension.class)
class EventDgsQueryTest {

    @Mock
    private EventSot eventSot;

    @Mock
    private Event event1;

    @Mock
    private Event event2;

    private EventDgsQuery eventDgsQuery;

    @BeforeEach
    void setUp() {
        eventDgsQuery = new EventDgsQuery(eventSot);
    }

    @Test
    void events_ShouldReturnAllEvents() {
        when(eventSot.getAllEvents()).thenReturn(List.of(event1, event2));

        var result = eventDgsQuery.events();

        assertThat(result).hasSize(2);
        assertThat(result).containsExactly(event1, event2);
        verify(eventSot).getAllEvents();
    }

    @Test
    void events_WhenNoEvents_ShouldReturnEmptyList() {
        when(eventSot.getAllEvents()).thenReturn(List.of());

        var result = eventDgsQuery.events();

        assertThat(result).isEmpty();
        verify(eventSot).getAllEvents();
    }

    @Test
    void eventByReferenceId_WhenEventExists_ShouldReturnEvent() {
        var referenceId = "event-ref-1";
        when(eventSot.getEventByReferenceId(referenceId)).thenReturn(Optional.of(event1));

        var result = eventDgsQuery.eventByReferenceId(referenceId);

        assertThat(result).isEqualTo(event1);
        verify(eventSot).getEventByReferenceId(referenceId);
    }

    @Test
    void eventByReferenceId_WhenEventDoesNotExist_ShouldReturnNull() {
        var referenceId = "non-existent-event";
        when(eventSot.getEventByReferenceId(referenceId)).thenReturn(Optional.empty());

        var result = eventDgsQuery.eventByReferenceId(referenceId);

        assertThat(result).isNull();
        verify(eventSot).getEventByReferenceId(referenceId);
    }
}
