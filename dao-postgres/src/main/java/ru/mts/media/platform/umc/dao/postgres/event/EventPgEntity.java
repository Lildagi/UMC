package ru.mts.media.platform.umc.dao.postgres.event;

import jakarta.persistence.*;
import lombok.Data;
import ru.mts.media.platform.umc.dao.postgres.venue.VenuePgEntity;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Data
@Table(name = "event")
public class EventPgEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    @ManyToMany
    @JoinTable(
        name = "event_venue",
        joinColumns = @JoinColumn(name = "event_id"),
        inverseJoinColumns = {
            @JoinColumn(name = "venue_brand", referencedColumnName = "brand"),
            @JoinColumn(name = "venue_provider", referencedColumnName = "provider"),
            @JoinColumn(name = "venue_external_id", referencedColumnName = "externalId")
        }
    )
    private Set<VenuePgEntity> venues;
} 