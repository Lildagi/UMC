package ru.mts.media.platform.umc.dao.postgres.event;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
interface EventPgRepository extends JpaRepository<EventPgEntity, UUID>, JpaSpecificationExecutor<EventPgEntity> {
    List<EventPgEntity> findAllByVenue_BrandAndVenue_ProviderAndVenue_ExternalId(String brand, String provider, String externalId);
}
