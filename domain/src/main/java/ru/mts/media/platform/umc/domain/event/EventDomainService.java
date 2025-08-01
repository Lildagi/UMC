package ru.mts.media.platform.umc.domain.event;

import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.SaveEventInput;

public interface EventDomainService {
    EventSave save(FullExternalId id, SaveEventInput input);
} 