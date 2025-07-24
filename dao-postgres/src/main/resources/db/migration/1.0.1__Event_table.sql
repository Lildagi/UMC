CREATE TABLE IF NOT EXISTS event
(
    id         UUID PRIMARY KEY,
    name       VARCHAR(255)                NOT NULL,
    start_time TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    end_time   TIMESTAMP WITHOUT TIME ZONE NOT NULL
);

CREATE TABLE IF NOT EXISTS event_venue
(
    event_id           UUID         NOT NULL,
    venue_reference_id VARCHAR(255) NOT NULL,
    PRIMARY KEY (event_id, venue_reference_id),
    CONSTRAINT fk_event FOREIGN KEY (event_id) REFERENCES event (id) ON DELETE CASCADE,
    CONSTRAINT fk_venue FOREIGN KEY (venue_reference_id) REFERENCES venue (reference_id) ON DELETE CASCADE
);