CREATE TABLE IF NOT EXISTS event_publication (
    id UUID NOT NULL PRIMARY KEY,
    event_type VARCHAR(255) NOT NULL,
    listener_id VARCHAR(255) NOT NULL,
    publication_date TIMESTAMP,
    completion_date TIMESTAMP,
    serialized_event TEXT NOT NULL
);

ALTER TABLE IF EXISTS event_publication
    ALTER COLUMN serialized_event TYPE TEXT;

ALTER TABLE IF EXISTS event_publication
    ALTER COLUMN event_type TYPE TEXT;

ALTER TABLE IF EXISTS event_publication
    ALTER COLUMN listener_id TYPE TEXT;
