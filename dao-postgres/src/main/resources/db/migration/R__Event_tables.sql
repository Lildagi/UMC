-- Таблица для событий
CREATE TABLE event
(
    brand        VARCHAR(255) NOT NULL,
    provider     VARCHAR(255) NOT NULL,
    external_id  VARCHAR(255) NOT NULL,
    reference_id VARCHAR(255) NOT NULL,
    name         VARCHAR(255) NOT NULL,
    start_time   TIMESTAMP    NOT NULL,
    end_time     TIMESTAMP    NOT NULL,
    PRIMARY KEY (brand, provider, external_id)
);

CREATE UNIQUE INDEX idx_event_reference_id ON event(reference_id);

-- Таблица связи Many-to-Many между Event и Venue
CREATE TABLE event_venue
(
    event_brand       VARCHAR(255) NOT NULL,
    event_provider    VARCHAR(255) NOT NULL,
    event_external_id VARCHAR(255) NOT NULL,
    venue_brand       VARCHAR(255) NOT NULL,
    venue_provider    VARCHAR(255) NOT NULL,
    venue_external_id VARCHAR(255) NOT NULL,
    PRIMARY KEY (event_brand, event_provider, event_external_id, venue_brand, venue_provider, venue_external_id),
    FOREIGN KEY (event_brand, event_provider, event_external_id) REFERENCES event(brand, provider, external_id) ON DELETE CASCADE,
    FOREIGN KEY (venue_brand, venue_provider, venue_external_id) REFERENCES venue(brand, provider, external_id) ON DELETE CASCADE
);

-- Индексы для оптимизации запросов
CREATE INDEX idx_event_venue_event ON event_venue(event_brand, event_provider, event_external_id);
CREATE INDEX idx_event_venue_venue ON event_venue(venue_brand, venue_provider, venue_external_id); 