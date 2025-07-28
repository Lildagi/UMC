package ru.mts.media.platform.umc.dao.postgres.event;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import ru.mts.media.platform.umc.Application;

import static org.assertj.core.api.Assertions.*;

@DataJpaTest
@SpringBootTest(classes = Application.class)
class EventPgDaoTest {
    @Autowired EventPgRepository repository;

    @Test
    void saveAndFind() {
        EventPgEntity entity = new EventPgEntity();
        entity.setName("Test Event");
        entity.setStartTime(java.time.LocalDateTime.now());
        entity.setEndTime(java.time.LocalDateTime.now().plusHours(1));
        EventPgEntity saved = repository.save(entity);
        assertThat(saved.getId()).isNotNull();
        assertThat(repository.findById(saved.getId())).isPresent();
    }
} 