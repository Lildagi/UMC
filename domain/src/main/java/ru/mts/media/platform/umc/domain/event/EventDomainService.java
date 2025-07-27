package ru.mts.media.platform.umc.domain.event;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mts.media.platform.umc.domain.gql.types.CreateEventInput;
import ru.mts.media.platform.umc.domain.gql.types.Event;

/**
 * Доменный сервис для управления событиями (Event).
 */
@Service
@RequiredArgsConstructor
public class EventDomainService {
    private final EventCreator eventCreator;

    /**
     * Создает новое событие.
     *
     * @param input данные для создания события.
     * @return созданное событие.
     */
    public Event create(CreateEventInput input) {
        return eventCreator.create(input);
    }
}
