package ru.mts.media.platform.umc.dao.postgres.event;

import jakarta.persistence.*;
import lombok.Data;
import ru.mts.media.platform.umc.dao.postgres.common.FullExternalIdPk;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "event")
@Data
@IdClass(FullExternalIdPk.class)
public class EventPgEntity {
    @Id
    private String brand;

    @Id
    private String provider;

    @Id
    private String externalId;
    
    @Column(name = "reference_id", nullable = false, unique = true)
    private String referenceId;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;
    
    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;
    
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "event_venue",
        joinColumns = {
            @JoinColumn(name = "event_brand", referencedColumnName = "brand"),
            @JoinColumn(name = "event_provider", referencedColumnName = "provider"),
            @JoinColumn(name = "event_external_id", referencedColumnName = "external_id")
        },
        inverseJoinColumns = {
            @JoinColumn(name = "venue_brand", referencedColumnName = "brand"),
            @JoinColumn(name = "venue_provider", referencedColumnName = "provider"),
            @JoinColumn(name = "venue_external_id", referencedColumnName = "external_id")
        }
    )
    private Set<ru.mts.media.platform.umc.dao.postgres.venue.VenuePgEntity> venues;
} 