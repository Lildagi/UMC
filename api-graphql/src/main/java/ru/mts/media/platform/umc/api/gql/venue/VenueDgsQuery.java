package ru.mts.media.platform.umc.api.gql.venue;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsQuery;
import com.netflix.graphql.dgs.InputArgument;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueSot;

import java.util.List;

/**
 * GraphQL запросы для сущности Venue.
 */
@DgsComponent
@RequiredArgsConstructor
public class VenueDgsQuery {
    private final VenueSot sot;

    /**
     * Запрос для получения места проведения по его суррогатному идентификатору.
     *
     * @param id суррогатный идентификатор.
     * @return {@link Venue} или {@code null}, если не найдено.
     */
    @DgsQuery
    public Venue venueByReferenceId(@InputArgument String id) {
        return sot.getVenueByReferenceId(id).orElse(null);
    }

    /**
     * Запрос для получения всех мест проведения.
     *
     * @return список всех мест проведения.
     */
    @DgsQuery
    public List<Venue> venues() {
        return sot.findAll();
    }
}
