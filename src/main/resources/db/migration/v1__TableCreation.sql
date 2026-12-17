CREATE TABLE exercises (
    id              INTEGER PRIMARY KEY,
    name            TEXT NOT NULL,
    body_part       TEXT NOT NULL,
    equipment       TEXT NOT NULL,
    target          TEXT NOT NULL,
    category        TEXT NOT NULL,
    description     TEXT,
    instructions    JSONB NOT NULL DEFAULT '[]'::jsonb,
    is_hold         BOOLEAN NOT NULL DEFAULT FALSE,
    per_side        BOOLEAN NOT NULL DEFAULT FALSE,
    assisted        BOOLEAN NOT NULL DEFAULT FALSE,
    track           TEXT,
    machine_kind    TEXT,
    female_variant  INTEGER REFERENCES exercises(id),
    variant_of      INTEGER REFERENCES exercises(id),
    text_source     TEXT,
    raw_json        JSONB NOT NULL,
    CONSTRAINT chk_track_not_with_hold CHECK (NOT (is_hold AND track IS NOT NULL))
);

CREATE TABLE exercise_secondary_muscles (
    exercise_id  INTEGER NOT NULL REFERENCES exercises(id) ON DELETE CASCADE,
    muscle       TEXT NOT NULL,
    PRIMARY KEY (exercise_id, muscle)
);

CREATE TABLE exercise_needs (
    exercise_id  INTEGER NOT NULL REFERENCES exercises(id) ON DELETE CASCADE,
    equipment    TEXT NOT NULL,
    PRIMARY KEY (exercise_id, equipment)
);

CREATE TABLE exercise_muscle_map (
    exercise_id  INTEGER NOT NULL REFERENCES exercises(id) ON DELETE CASCADE,
    muscle       TEXT NOT NULL,
    weight       NUMERIC(4, 3) NOT NULL CHECK (weight >= 0 AND weight <= 1),
    PRIMARY KEY (exercise_id, muscle)
);

CREATE TABLE exercise_translations (
    exercise_id   INTEGER NOT NULL REFERENCES exercises(id) ON DELETE CASCADE,
    locale        TEXT NOT NULL,
    name          TEXT,
    description   TEXT,
    instructions  JSONB,
    PRIMARY KEY (exercise_id, locale)
);

CREATE INDEX idx_exercises_body_part ON exercises(body_part);
CREATE INDEX idx_exercises_equipment ON exercises(equipment);
CREATE INDEX idx_exercises_target ON exercises(target);
CREATE INDEX idx_exercises_category ON exercises(category);