CREATE TABLE IF NOT EXISTS shop.orders(
    id UUID PRIMARY KEY,
    product_id UUID NOT NULL,
    user_id UUID NOT NULL,
    FOREIGN KEY (product_id) REFERENCES shop.products (id),
    FOREIGN KEY (user_id) REFERENCES shop.users (id) ON DELETE CASCADE
)