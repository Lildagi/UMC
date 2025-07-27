package ru.mts.media.platform.umc.dao.postgres.event;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgEntity;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgMapper;
import ru.mts.media.platform.umc.domain.gql.types.CreateEventInput;
import ru.mts.media.platform.umc.domain.gql.types.Event;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING, uses = VenuePgMapper.class)
public interface EventPgMapper {
    Event asModel(EventPgEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "venue", source = "venue")
    @Mapping(target = "name", source = "input.name")
    EventPgEntity toEntity(CreateEventInput input, VenuePgEntity venue);
}
