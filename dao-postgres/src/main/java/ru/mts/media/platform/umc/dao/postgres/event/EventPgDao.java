package ru.mts.media.platform.umc.dao.postgres.event;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
@RequiredArgsConstructor
public class EventPgDao {
    private final EventPgRepository repository;

    public List<EventPgEntity> findAll() {
        return repository.findAll();
    }

    public EventPgEntity save(EventPgEntity event) {
        return repository.save(event);
    }
} 