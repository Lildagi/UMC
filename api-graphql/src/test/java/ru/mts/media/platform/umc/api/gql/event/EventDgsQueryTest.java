package ru.mts.media.platform.umc.api.gql.event;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventDgsQueryTest {

    @Mock
    private EventSot eventSot;

    @InjectMocks
    private EventDgsQuery eventDgsQuery;

    @Test
    void shouldReturnAllEvents() {
        // given
        var event = new Event();
        var expectedEvents = List.of(event);
        when(eventSot.findAll()).thenReturn(expectedEvents);

        // when
        var actualEvents = eventDgsQuery.events();

        // then
        assertEquals(expectedEvents, actualEvents);
    }
}
