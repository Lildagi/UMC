package ru.mts.media.platform.umc.dao.postgres.event;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgEntity;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Repository
interface EventPgRepository extends JpaRepository<EventPgEntity, UUID> {
    @Query("""
                SELECT DISTINCT e
                FROM EventPgEntity e
                LEFT JOIN FETCH e.venues
                WHERE e.id IN :ids
            """)
    List<EventPgEntity> findAllByIdWithVenues(@Param("ids") Collection<UUID> ids);

    void save(VenuePgEntity venuePgEntity);

    @Query("SELECT e FROM EventPgEntity e JOIN e.venues v WHERE CONCAT(v.brand, ':', v.provider, ':', v.externalId) IN :venueKeys ORDER BY e.startTime DESC")
    List<EventPgEntity> findRecentByVenueKeys(@Param("venueKeys") Set<String> keys);
}
