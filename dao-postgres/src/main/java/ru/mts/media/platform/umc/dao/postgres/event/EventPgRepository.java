package ru.mts.media.platform.umc.dao.postgres.event;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EventPgRepository extends JpaRepository<EventPgEntity, UUID> {

}
