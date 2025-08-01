package ru.mts.media.platform.umc.dao.postgres.event;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventPgRepository extends JpaRepository<EventPgEntity, ru.mts.media.platform.umc.dao.postgres.common.FullExternalIdPk> {

    Optional<EventPgEntity> findByReferenceId(String referenceId);

    @Query("""
            SELECT e FROM EventPgEntity e
            LEFT JOIN FETCH e.venues
            """)
    List<EventPgEntity> findAllWithVenues();

    @Query("""
            SELECT e FROM EventPgEntity e
            LEFT JOIN FETCH e.venues
            WHERE e.referenceId = :referenceId
            """)
    Optional<EventPgEntity> findByReferenceIdWithVenues(@Param("referenceId") String referenceId);
}
