CREATE TABLE event
(
    id                  UUID                        NOT NULL,
    name                VARCHAR(255)                NOT NULL,
    start_time          TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    end_time            TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    venue_brand         VARCHAR(255)                NOT NULL,
    venue_provider      VARCHAR(255)                NOT NULL,
    venue_external_id   VARCHAR(255)                NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (venue_brand, venue_provider, venue_external_id) REFERENCES venue (brand, provider, external_id)
);

CREATE INDEX idx_event_venue ON event (venue_brand, venue_provider, venue_external_id);
