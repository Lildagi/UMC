package ru.mts.media.platform.umc.domain.event;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import ru.mts.media.platform.umc.dao.postgres.event.EventPgEntity;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgEntity;
import ru.mts.media.platform.umc.domain.event.VenuePgMapper;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring", uses = {VenuePgMapper.class})
public interface EventPgMapper {

    DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    @Mapping(target = "id", expression = "java(entity.getId() == null ? null : String.valueOf(entity.getId()))")
    @Mapping(target = "startTime", source = "startTime", qualifiedByName = "localDateTimeToString")
    @Mapping(target = "endTime", source = "endTime", qualifiedByName = "localDateTimeToString")
    @Mapping(target = "venues", source = "venues")
    Event toEvent(EventPgEntity entity);

    List<Event> toEventList(List<EventPgEntity> entities);

    List<Venue> venuesSetToList(Set<VenuePgEntity> set);

    @Named("localDateTimeToString")
    default String localDateTimeToString(LocalDateTime dateTime) {
        return dateTime == null ? null : dateTime.format(formatter);
    }
}
