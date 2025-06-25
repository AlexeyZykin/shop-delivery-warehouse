CREATE TABLE IF NOT EXISTS delivery.orders (
    id UUID PRIMARY KEY,
    shop_order_id UUID NOT NULL,
    size INT NOT NULL CHECK (size BETWEEN 1 AND 3),
    create_date TIMESTAMP NOT NULL,
    location_x int,
    location_y int
);