CREATE TABLE IF NOT EXISTS delivery.courier (
    id UUID PRIMARY KEY,
    fio VARCHAR(255) NOT NULL,
    transport VARCHAR(31) NOT NULL
        CHECK (transport IN ('FOOT', 'MOTORCYCLE', 'CAR'))
);