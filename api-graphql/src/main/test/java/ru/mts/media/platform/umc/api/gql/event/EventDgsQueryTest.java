package ru.mts.media.platform.umc.api.gql.event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mts.media.platform.umc.domain.event.EventSot;
import ru.mts.media.platform.umc.domain.event.EventVenueSot;
import ru.mts.media.platform.umc.domain.gql.types.Event;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventDgsQueryTest {

    @Mock
    private EventVenueSot eventVenueSot;
    @Mock
    private EventSot eventSot;

    private Event event;

    @BeforeEach
    void setUp() {
        event = Event.newBuilder()
                .id(String.valueOf(UUID.randomUUID()))
                .name("Test Name")
                .startTime(LocalDateTime.MIN)
                .endTime(LocalDateTime.MAX)
                .build();
    }

    @Test
    void findEvents() {
        when(eventSot.findEvents()).thenReturn(List.of(event));
        when(eventVenueSot.findRefIdsByEventIds(Set.of(event.getId()))).thenReturn(List.of("test"));


        List<Event> events = eventSot.findEvents();
        assertThat(events).isNotEmpty();
        assertThat(events.getFirst()).isEqualTo(event);
    }

}