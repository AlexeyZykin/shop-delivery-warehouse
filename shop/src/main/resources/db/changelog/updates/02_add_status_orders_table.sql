ALTER TABLE shop.orders
ADD COLUMN status order_status NOT NULL DEFAULT 'NEW';

UPDATE shop.orders
SET status = 'SUCCESS';

