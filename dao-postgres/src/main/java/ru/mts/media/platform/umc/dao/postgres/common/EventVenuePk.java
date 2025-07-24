package ru.mts.media.platform.umc.dao.postgres.common;

import lombok.Data;

import java.io.Serializable;
import java.util.UUID;

@Data
public class EventVenuePk implements Serializable {
    private UUID eventId;
    private UUID venueReferenceId;
}
