CREATE TABLE interests (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    interest_name VARCHAR NOT NULL UNIQUE
);

INSERT INTO interests (interest_name) VALUES
    ('Building products'),
    ('Working with data'),
    ('Training models'),
    ('Chatbots and assistants'),
    ('AI agents and automation'),
    ('Search and recommendations'),
    ('Images and video'),
    ('Speech and audio'),
    ('Backend systems'),
    ('Cloud and infrastructure'),
    ('Performance and scaling'),
    ('AI safety and security'),
    ('Research and papers'),
    ('Developer tools'),
    ('Teaching and writing');

CREATE TABLE assessment_interests(
    assessment_id BIGINT NOT NULL REFERENCES assessments (id),
    interest_id BIGINT NOT NULL REFERENCES interests (id),
    PRIMARY KEY (assessment_id, interest_id) 
);