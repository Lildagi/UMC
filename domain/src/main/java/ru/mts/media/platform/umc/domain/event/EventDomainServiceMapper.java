package ru.mts.media.platform.umc.domain.event;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.SaveEventInput;

import java.util.UUID;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
interface EventDomainServiceMapper {
    @Mapping(target = "venue", ignore = true)
    @Mapping(target = "id", expression = "java(getUUID())")
    Event patch(@MappingTarget Event src, SaveEventInput updates);

    @Mapping(target = "venue", ignore = true)
    @Mapping(target = "id", ignore = true)
    Event fromInput(SaveEventInput input);

    default String getUUID() {
        return String.valueOf(UUID.randomUUID());
    }
}
