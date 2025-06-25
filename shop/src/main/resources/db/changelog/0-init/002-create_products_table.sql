CREATE TABLE IF NOT EXISTS shop.products (
    id UUID PRIMARY KEY,
    warehouse_id UUID NOT NULL,
    name VARCHAR(255) NOT NULL,
    size INTEGER CHECK (size BETWEEN 1 AND 3)
);