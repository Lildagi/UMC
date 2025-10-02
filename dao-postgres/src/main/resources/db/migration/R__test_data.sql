INSERT INTO venue (brand, provider, external_id, reference_id, name)
VALUES ('BrandA', 'ProviderX', 'ext123', 'ref001', 'Main Hall'),
       ('BrandB', 'ProviderY', 'ext234', 'ref002', 'Conference Room'),
       ('BrandA', 'ProviderX', 'ext345', 'ref003', 'Auditorium');

INSERT INTO event (id, name, start_time, end_time)
VALUES (1, 'Concert', '2025-10-01 19:00:00', '2025-10-01 22:00:00'),
       (2, 'Tech Talk', '2025-10-02 09:00:00', '2025-10-02 11:00:00'),
       (3, 'Workshop', '2025-10-03 13:00:00', '2025-10-03 16:00:00');

INSERT INTO event_venue (event_id, reference_id)
VALUES (1, 'ref001'),
       (2, 'ref002'),
       (3, 'ref001');
