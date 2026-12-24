CREATE TABLE assessment_skills(
    assessment_id BIGINT NOT NULL REFERENCES assessments (id),
    skill_id BIGINT NOT NULL REFERENCES skills (id),
    PRIMARY KEY (assessment_id, skill_id) 
);