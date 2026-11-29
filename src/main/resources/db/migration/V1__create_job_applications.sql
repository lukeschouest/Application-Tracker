CREATE TABLE job_applications (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company text NOT NULL,
    position text NOT NULL,
    status text NOT NULL
);