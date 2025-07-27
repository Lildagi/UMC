package ru.mts.media.platform.umc.domain.venue;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import ru.mts.media.platform.umc.domain.gql.types.FullExternalId;
import ru.mts.media.platform.umc.domain.gql.types.SaveVenueInput;
import ru.mts.media.platform.umc.domain.gql.types.Venue;

import java.util.Optional;

/**
 * Доменный сервис для управления местами проведения (Venue).
 */
@Service
@RequiredArgsConstructor
public class VenueDomainService {
    private final ApplicationEventPublisher eventPublisher;
    private final VenueSot sot;
    private final VenueDomainServiceMapper mapper;

    /**
     * Сохраняет (обновляет) информацию о месте проведения.
     * <p>
     * Находит существующее место проведения по идентификатору, применяет к нему изменения
     * из {@code input}, публикует событие {@link VenueSave} для сохранения
     * и возвращает это событие.
     *
     * @param id    идентификатор места проведения для обновления.
     * @param input данные для обновления.
     * @return событие {@link VenueSave} с обновленной сущностью, или {@code null} если сущность не найдена.
     */
    public VenueSave save(FullExternalId id, SaveVenueInput input) {
        Optional<Venue> existingVenue = sot.getVenueById(id);
        if (existingVenue.isEmpty()) {
            return null;
        }

        Venue venueToUpdate = existingVenue.get();
        mapper.patch(venueToUpdate, input);

        var saveEvent = new VenueSave(venueToUpdate);
        eventPublisher.publishEvent(saveEvent);

        return saveEvent;
    }
}
