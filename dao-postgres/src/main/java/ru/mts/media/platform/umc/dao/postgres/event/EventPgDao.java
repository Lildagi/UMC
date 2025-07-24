package ru.mts.media.platform.umc.dao.postgres.event;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EventPgDao {

    private final EventPgRepository repository;
    private final EventPgMapper mapper;

}
