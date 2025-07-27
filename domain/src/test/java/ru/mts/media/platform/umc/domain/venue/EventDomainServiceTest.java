
package ru.mts.media.platform.umc.domain.venue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mts.media.platform.umc.domain.event.EventCreator;
import ru.mts.media.platform.umc.domain.event.EventDomainService;
import ru.mts.media.platform.umc.domain.gql.types.CreateEventInput;
import ru.mts.media.platform.umc.domain.gql.types.Event;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventDomainServiceTest {

    @Mock
    private EventCreator eventCreator;

    @InjectMocks
    private EventDomainService eventDomainService;

    @Test
    void shouldCreateEvent() {
        // given
        var input = new CreateEventInput();
        var expectedEvent = new Event();
        when(eventCreator.create(input)).thenReturn(expectedEvent);

        // when
        var actualEvent = eventDomainService.create(input);

        // then
        assertEquals(expectedEvent, actualEvent);
        verify(eventCreator).create(input);
    }
}
