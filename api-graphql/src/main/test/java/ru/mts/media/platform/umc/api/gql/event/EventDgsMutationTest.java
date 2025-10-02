package ru.mts.media.platform.umc.api.gql.event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.SaveEventInput;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventDgsMutationTest {

    @Mock
    private EventDgsMutation eventDgsMutation;
    private SaveEventInput input;
    private Event event;

    @BeforeEach
    void setUp() {
        event = Event.newBuilder()
                .id(String.valueOf(UUID.randomUUID()))
                .name("Test Name")
                .startTime(LocalDateTime.MIN)
                .endTime(LocalDateTime.MAX)
                .build();
        input = SaveEventInput.newBuilder()
                .venueReferenceId("test")
                .name("Test Name")
                .startTime(LocalDateTime.MIN)
                .endTime(LocalDateTime.MAX)
                .build();
    }

    @Test
    void saveEvent() {
        when(eventDgsMutation.saveEvent(input)).thenReturn(event);

        Event actual = eventDgsMutation.saveEvent(input);
        assertThat(actual).isEqualTo(event);
    }
}