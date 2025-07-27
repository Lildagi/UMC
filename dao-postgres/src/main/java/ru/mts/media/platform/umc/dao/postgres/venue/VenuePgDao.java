package ru.mts.media.platform.umc.dao.postgres.venue;

import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueSave;
import ru.mts.media.platform.umc.domain.venue.VenueSot;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * DAO для работы с сущностями Venue.
 */
@Component
@RequiredArgsConstructor
public class VenuePgDao implements VenueSot {
    private final VenuePgRepository repository;
    private final VenuePgMapper mapper;

    public VenuePgEntity save(VenuePgEntity entity) {
        return repository.save(entity);
    }

    public VenuePgEntity findEntityByReferenceId(String id) {
        return repository.findByReferenceId(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Venue> getVenueByReferenceId(String id) {
        return Optional.ofNullable(repository.findByReferenceId(id))
                .map(mapper::asModel);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Venue> getVenueById(FullExternalId externalId) {
        return repository.findById(mapper.asPk(externalId))
                .map(mapper::asModel);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Venue> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::asModel)
                .collect(Collectors.toList());
    }

    /**
     * Обрабатывает событие сохранения {@link Venue}.
     *
     * @param event событие сохранения.
     */
    @EventListener
    @Transactional
    public void handleVenueCreatedEvent(VenueSave event) {
        event.unwrap().ifPresent(venue -> {
            var entity = mapper.asEntity(venue);
            repository.save(entity);
        });
    }
}
