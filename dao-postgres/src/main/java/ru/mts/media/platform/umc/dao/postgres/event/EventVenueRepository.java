package ru.mts.media.platform.umc.dao.postgres.event;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mts.media.platform.umc.dao.postgres.common.EventVenuePk;

import java.util.List;
import java.util.UUID;

public interface EventVenueRepository extends JpaRepository<EventVenueLinkEntity, EventVenuePk> {

    List<EventVenueLinkEntity> findByEventId(UUID eventId);

    List<EventVenueLinkEntity> findByVenueReferenceId(String referenceId);

}
