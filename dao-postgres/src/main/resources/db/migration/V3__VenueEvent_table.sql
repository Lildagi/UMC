CREATE TABLE if not exists venue_event
(
    event_id          UUID    NOT NULL,
    venue_brand       VARCHAR NOT NULL,
    venue_provider    VARCHAR NOT NULL,
    venue_external_id VARCHAR NOT NULL,
    PRIMARY KEY (event_id, venue_brand, venue_provider, venue_external_id),
    FOREIGN KEY (event_id)
        REFERENCES event (id)
        ON DELETE CASCADE,
    FOREIGN KEY (venue_brand, venue_provider, venue_external_id)
        REFERENCES venue (brand, provider, external_id)
        ON DELETE CASCADE
);