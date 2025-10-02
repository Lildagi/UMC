package ru.mts.media.platform.umc.api.gql.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalIdInput;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface FullExternalIdMapper {
    /**
     * Формирование {@link FullExternalId}
     *
     * @param input {@link FullExternalIdInput}
     * @return {@link FullExternalId}
     */
    FullExternalId toFullExternalId(FullExternalIdInput input);
}
