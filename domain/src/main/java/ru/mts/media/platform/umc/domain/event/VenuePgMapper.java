package ru.mts.media.platform.umc.domain.event;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgEntity;
import ru.mts.media.platform.umc.domain.event.EventPgMapper;
import ru.mts.media.platform.umc.domain.gql.types.SaveVenueInput;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = "spring", uses = {EventPgMapper.class})
public interface VenuePgMapper {
        @Mapping(target = "id", source = "referenceId")
        @Mapping(target = "externalId.brandId", source = "brand")
        @Mapping(target = "externalId.providerId", source = "provider")
        @Mapping(target = "externalId.externalId", source = "externalId")
        @Mapping(target = "events", source = "events")
        Venue toVenue(VenuePgEntity entity);

}
