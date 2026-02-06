CREATE TABLE courses
(
    id          BIGINT,
    title       VARCHAR(255) NOT NULL,
    description TEXT,
    price       DECIMAL,
    created_at  TIMESTAMP WITHOUT TIME ZONE
);
