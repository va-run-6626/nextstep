CREATE TABLE skills (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    skill_name VARCHAR NOT NULL UNIQUE
);

INSERT INTO skills (skill_name) VALUES
    ('Java'),
    ('Docker'),
    ('Git'),
    ('GitHub'),
    ('Spring Boot'),
    ('MongoDB'),
    ('Express'),
    ('React'),
    ('Node.js'),
    ('LLD'),
    ('DSA'),
    ('PostgreSQL'),
    ('Python'),
    ('Flyway');