package ru.mts.media.platform.umc.domain.event;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import ru.mts.media.platform.umc.dao.postgres.event.EventPgDao;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgRepository;
import ru.mts.media.platform.umc.dao.postgres.event.EventPgRepository;

import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EventDomainServiceTest {
    @Mock EventPgDao eventPgDao;
    @Mock VenuePgRepository venuePgRepository;
    @Mock VenuePgMapper venuePgMapper;
    @Mock EventPgRepository eventPgRepository;
    @Mock EventPgMapper eventPgMapper;
    @Mock EventDomainServiceMapper eventDomainServiceMapper;
    @InjectMocks EventDomainService service;

    public EventDomainServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllEvents_returnsList() {
        when(eventPgDao.findAll()).thenReturn(Collections.emptyList());
        assertTrue(service.getAllEvents().isEmpty());
    }
} 