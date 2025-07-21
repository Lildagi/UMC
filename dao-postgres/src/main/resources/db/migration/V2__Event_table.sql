CREATE TABLE if not exists event
(
    id           UUID PRIMARY KEY,
    name         VARCHAR(255)        NOT NULL,
    start_time   TIMESTAMP           NOT NULL,
    end_time     TIMESTAMP           NOT NULL,
    reference_id VARCHAR(255) UNIQUE NOT NULL
);