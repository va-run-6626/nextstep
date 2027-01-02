DELETE FROM assessment_skills;
DELETE FROM assessment_interests;
DELETE FROM assessments;
ALTER TABLE assessments ADD COLUMN owner_id VARCHAR(255) NOT NULL;