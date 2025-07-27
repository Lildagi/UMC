package ru.mts.media.platform.umc.dao.postgres.venue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mts.media.platform.umc.dao.postgres.common.FullExternalIdPk;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueSave;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VenuePgDaoTest {

    @Mock
    private VenuePgRepository repository;
    @Mock
    private VenuePgMapper mapper;

    @InjectMocks
    private VenuePgDao venuePgDao;

    @Test
    void shouldGetVenueByReferenceId() {
        // given
        String refId = "ref-1";
        var entity = new VenuePgEntity();
        var model = new Venue();
        when(repository.findByReferenceId(refId)).thenReturn(entity);
        when(mapper.asModel(entity)).thenReturn(model);

        // when
        Optional<Venue> result = venuePgDao.getVenueByReferenceId(refId);

        // then
        assertTrue(result.isPresent());
        assertEquals(model, result.get());
    }

    @Test
    void shouldGetVenueById() {
        // given
        var externalId = new FullExternalId();
        var pk = new FullExternalIdPk();
        var entity = new VenuePgEntity();
        var model = new Venue();
        when(mapper.asPk(externalId)).thenReturn(pk);
        when(repository.findById(pk)).thenReturn(Optional.of(entity));
        when(mapper.asModel(entity)).thenReturn(model);

        // when
        Optional<Venue> result = venuePgDao.getVenueById(externalId);

        // then
        assertTrue(result.isPresent());
        assertEquals(model, result.get());
    }

    @Test
    void shouldFindAllVenues() {
        // given
        var entity = new VenuePgEntity();
        var model = new Venue();
        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.asModel(entity)).thenReturn(model);

        // when
        var result = venuePgDao.findAll();

        // then
        assertEquals(List.of(model), result);
    }

    @Test
    void shouldHandleVenueCreatedEvent() {
        // given
        var model = new Venue();
        var event = new VenueSave(model);
        var entity = new VenuePgEntity();
        when(mapper.asEntity(model)).thenReturn(entity);

        // when
        venuePgDao.handleVenueCreatedEvent(event);

        // then
        verify(repository).save(entity);
    }
}
