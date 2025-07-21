package ru.mts.media.platform.umc.dao.postgres.event;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgMapper;
import ru.mts.media.platform.umc.domain.gql.types.Event;

@Mapper(
        componentModel = "spring",
        uses = {VenuePgMapper.class}
)
public interface EventPgMapper {

    @Mapping(target = "venues", source = "venues")
    Event toDomain(EventPgEntity entity);

    @Mapping(target = "venues", source = "venues")
    EventPgEntity toEntity(Event domain);
}
