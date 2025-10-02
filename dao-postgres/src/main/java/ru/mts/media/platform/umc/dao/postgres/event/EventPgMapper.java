package ru.mts.media.platform.umc.dao.postgres.event;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.List;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface EventPgMapper {

    @Mapping(target = "venue", ignore = true)
    Event asModel(EventPgEntity eventPg);

    @Mapping(target = "venueReferenceIds", source = "event.venue", qualifiedByName = "getVenueRefIds")
    EventPgEntity asEntity(Event event);

    @Named("getVenueRefIds")
    default List<String> getVenueRefIds(List<Venue> venues) {
        return venues.stream().map(Venue::getId).toList();
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "eventId", source = "event.id")
    @Mapping(target = "referenceId", source = "venueReferenceId")
    EventVenueEntity asEventVenueEntity(EventPgEntity event, String venueReferenceId);

}
