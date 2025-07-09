ALTER TABLE warehouse.orders ALTER COLUMN status SET DEFAULT 'NEW';
ALTER TABLE warehouse.orders ALTER COLUMN status SET NOT NULL;