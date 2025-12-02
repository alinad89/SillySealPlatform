-- Seed a game projection for lobby testing
BEGIN;

-- Main projection row
INSERT INTO game_projections (
    id,
    key,
    name,
    description,
    rules,
    short_description,
    version,
    url,
    thumbnail_url,
    cover_image_url,
    developer_name
) VALUES (
    '11111111-1111-1111-1111-111111111111',
    'demo-lobby-game',
    'Demo Lobby Game',
    'Lightweight game seed used for lobby creation tests.',
    'Have fun and finish a round.',
    'Short blurb',
    '1.0.0',
    'https://example.com/game',
    'https://example.com/thumb.png',
    'https://example.com/cover.png',
    'Test Developer'
) ON CONFLICT (id) DO NOTHING;

-- Optional tag entry
INSERT INTO game_projection_tags (game_id, tag)
VALUES ('11111111-1111-1111-1111-111111111111', 'RACING')
ON CONFLICT DO NOTHING;

-- Optional achievement entry
INSERT INTO game_projection_achievements (
    game_id,
    achievement_id,
    name,
    icon_url,
    instructions
) VALUES (
    '11111111-1111-1111-1111-111111111111',
    '22222222-2222-2222-2222-222222222222',
    'First Lap',
    'https://example.com/achievement.png',
    'Complete your first match.'
) ON CONFLICT DO NOTHING;

COMMIT;
