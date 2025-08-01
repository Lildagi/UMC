package ru.mts.media.platform.umc.domain.event;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.SaveEventInput;
import ru.mts.media.platform.umc.domain.gql.types.Event;

import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class EventDomainServiceImpl implements EventDomainService {
    private final ApplicationEventPublisher eventPublisher;
    private final EventSot sot;
    private final EventDomainServiceMapper mapper;

    @Transactional
    public EventSave save(FullExternalId id, SaveEventInput input) {
        var evt = sot.getEventById(id)
                .map(applyPatch(input))
                .map(EventSave::new)
                .orElse(null);

        eventPublisher.publishEvent(evt);

        return evt;
    }

    private Function<Event, Event> applyPatch(SaveEventInput updates) {
        return x -> mapper.patch(x, updates);
    }
} 