package ru.mts.media.platform.umc.domain.event;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.mts.media.platform.umc.domain.gql.types.Event;
import ru.mts.media.platform.umc.domain.gql.types.SaveEventInput;

@Mapper(componentModel = "spring")
public interface EventDomainServiceMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "venues", ignore = true)
    Event fromInput(SaveEventInput input);
} 