package ru.mts.media.platform.umc.dao.postgres.event;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgEntity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Data
@Table(name = "event")
public class EventPgEntity {

    @Id
    private UUID id;

    private String name;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    @ManyToMany(mappedBy = "events")
    private List<VenuePgEntity> venue;
}
