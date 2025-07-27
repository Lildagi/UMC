package ru.mts.media.platform.umc.api.gql.venue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueSot;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VenueDgsQueryTest {

    @Mock
    private VenueSot venueSot;

    @InjectMocks
    private VenueDgsQuery venueDgsQuery;

    @Test
    void shouldReturnAllVenues() {
        // given
        var venue = new Venue();
        var expectedVenues = List.of(venue);
        when(venueSot.findAll()).thenReturn(expectedVenues);

        // when
        var actualVenues = venueDgsQuery.venues();

        // then
        assertEquals(expectedVenues, actualVenues);
    }

    @Test
    void shouldReturnVenueByReferenceId() {
        // given
        String refId = "ref-1";
        var expectedVenue = new Venue();
        when(venueSot.getVenueByReferenceId(refId)).thenReturn(Optional.of(expectedVenue));

        // when
        var actualVenue = venueDgsQuery.venueByReferenceId(refId);

        // then
        assertEquals(expectedVenue, actualVenue);
    }

    @Test
    void shouldReturnNullWhenVenueByReferenceIdNotFound() {
        // given
        String refId = "ref-1";
        when(venueSot.getVenueByReferenceId(refId)).thenReturn(Optional.empty());

        // when
        var actualVenue = venueDgsQuery.venueByReferenceId(refId);

        // then
        assertNull(actualVenue);
    }
}
