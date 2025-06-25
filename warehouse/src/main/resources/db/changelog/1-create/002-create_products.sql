CREATE TABLE IF NOT EXISTS warehouse.products (
    id    UUID PRIMARY KEY,
    name  VARCHAR(255) UNIQUE NOT NULL,
    size  INT NOT NULL CHECK (size BETWEEN 1 AND 3),
    count INT NOT NULL
);