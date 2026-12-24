CREATE TABLE assessments (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    weekly_hours INTEGER NOT NULL CHECK( weekly_hours BETWEEN 1 AND 60),
    target_role VARCHAR(200),
    other_skills VARCHAR(200),
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);