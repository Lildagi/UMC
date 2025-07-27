package ru.mts.media.platform.umc.domain.venue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.SaveVenueInput;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VenueDomainServiceTest {

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @Mock
    private VenueSot sot;

    @Mock
    private VenueDomainServiceMapper mapper;

    @InjectMocks
    private VenueDomainService venueDomainService;

    @Test
    void shouldSaveVenueWhenExists() {
        // given
        var id = new FullExternalId();
        var input = new SaveVenueInput();
        var existingVenue = new Venue();
        when(sot.getVenueById(id)).thenReturn(Optional.of(existingVenue));

        // when
        var result = venueDomainService.save(id, input);

        // then
        assertNotNull(result);
        verify(mapper).patch(existingVenue, input);
        var eventCaptor = ArgumentCaptor.forClass(VenueSave.class);
        verify(eventPublisher).publishEvent(eventCaptor.capture());
        assertEquals(existingVenue, eventCaptor.getValue().getEntity());
    }

    @Test
    void shouldNotSaveVenueWhenNotExists() {
        // given
        var id = new FullExternalId();
        var input = new SaveVenueInput();
        when(sot.getVenueById(id)).thenReturn(Optional.empty());

        // when
        var result = venueDomainService.save(id, input);

        // then
        assertNull(result);
        verify(eventPublisher, never()).publishEvent(any(VenueSave.class));
    }
}
