package ru.mts.media.platform.umc.api.gql.venue;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsMutation;
import com.netflix.graphql.dgs.InputArgument;
import lombok.RequiredArgsConstructor;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.SaveVenueInput;
import ru.mts.media.platform.umc.domain.gql.types.Venue;
import ru.mts.media.platform.umc.domain.venue.VenueDomainService;
import ru.mts.media.platform.umc.domain.venue.VenueSave;

import java.util.Optional;

/**
 * GraphQL мутации для сущности Venue.
 */
@DgsComponent
@RequiredArgsConstructor
public class VenueDgsMutation {
    private final VenueDomainService domainService;

    /**
     * Мутация для сохранения (обновления) места проведения.
     *
     * @param id    идентификатор места проведения.
     * @param input данные для сохранения.
     * @return обновленное место проведения или {@code null}, если оно не найдено.
     */
    @DgsMutation
    public Venue saveVenue(@InputArgument FullExternalId id,
                           @InputArgument SaveVenueInput input) {
        return Optional.ofNullable(domainService.save(id, input))
                .map(VenueSave::getEntity)
                .orElse(null);
    }
}
