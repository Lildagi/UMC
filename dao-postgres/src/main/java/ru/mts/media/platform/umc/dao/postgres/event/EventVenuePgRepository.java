package ru.mts.media.platform.umc.dao.postgres.event;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
interface EventVenuePgRepository extends JpaRepository<EventVenueEntity, Long> {

    @Query(value = "select eventId from EventVenueEntity where referenceId in :refIds")
    List<String> findAllEventIdsByRefIds(Set<String> refIds);

    @Query(value = "select referenceId from EventVenueEntity where eventId in :eventIds")
    List<String> findAllRefIdsByEventIds(Set<String> eventIds);
}
