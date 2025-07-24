package ru.mts.media.platform.umc.dao.postgres.event;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface EventPgMapper {

    @Mapping(target = "startTime", source = "startTime", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    @Mapping(target = "endTime", source = "endTime", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    EventPgEntity asEntity(Event event);

    @Mapping(target = "venues", ignore = true)
    @Mapping(target = "startTime", source = "startTime", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    @Mapping(target = "endTime", source = "endTime", dateFormat = "yyyy-MM-dd'T'HH:mm:ss")
    Event asModel(EventPgEntity entity);

    @Mapping(target = "eventId", expression = "java(UUID.fromString(event.getId()))")
    @Mapping(target = "venueReferenceId", source = "venue.id")
    EventVenueLinkEntity mapToLink(Event event, Venue venue);

}
